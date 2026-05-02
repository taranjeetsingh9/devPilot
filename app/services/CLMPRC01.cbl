       IDENTIFICATION DIVISION.
       PROGRAM-ID. CLMPRC01.
      ******************************************************************
      * CLAIM PROCESSING PROGRAM - CLMPRC01
      * ORIGINAL AUTHOR: DAVE MITCHELL - 2009
      * LAST MODIFIED: SARAH CHEN - 2021 (NS-4521)
      *
      * PURPOSE: PROCESS INCOMING CLAIMS AND VALIDATE AGAINST POLICY
      *
      * CALLED BY: CLMAPI, BATCH JOBS, LEGACY INTERFACES
      *
      * REVISION HISTORY:
      * 2009-03-15 DAVE    - INITIAL VERSION
      * 2012-06-20 MIKE    - ADDED FRAUD CHECKS (NS-1204)
      * 2015-11-03 DAVE    - ADDED DEDUCTIBLE LOGIC (NS-2891)
      * 2018-04-12 SARAH   - FIXED COPAY BUG (NS-3456)
      * 2019-08-22 MIKE    - REMOVED LEGASYS CALLS (NS-3890)
      * 2021-02-10 SARAH   - ADDED VALIDATION (NS-4521)
      *
      * TODO: REFACTOR THIS ENTIRE PROGRAM - DAVE 2015
      * TODO: CONSOLIDATE WITH CLMVAL02 - MIKE 2019
      * TODO: ADD UNIT TESTS - SARAH 2021
      * TODO: FIX HARDCODED VALUES - SARAH 2021
      * TODO: REMOVE DEAD CODE BELOW - DAVE 2016
      ******************************************************************
       
       ENVIRONMENT DIVISION.
       CONFIGURATION SECTION.
       SOURCE-COMPUTER. IBM-MAINFRAME.
       OBJECT-COMPUTER. IBM-MAINFRAME.
       
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT CLAIM-FILE
               ASSIGN TO CLAIMDAT
               ORGANIZATION IS SEQUENTIAL
               ACCESS MODE IS SEQUENTIAL
               FILE STATUS IS WS-CLAIM-FILE-STATUS.
           
           SELECT POLICY-FILE
               ASSIGN TO POLICYDAT
               ORGANIZATION IS INDEXED
               ACCESS MODE IS RANDOM
               RECORD KEY IS POL-KEY
               FILE STATUS IS WS-POLICY-FILE-STATUS.
       
       DATA DIVISION.
       FILE SECTION.
       FD  CLAIM-FILE
           RECORDING MODE IS F
           BLOCK CONTAINS 0 RECORDS.
       COPY CLMCPY.
       
       FD  POLICY-FILE
           RECORDING MODE IS F
           BLOCK CONTAINS 0 RECORDS.
       COPY POLCPY.
       
       WORKING-STORAGE SECTION.
       
       01  WS-FILE-STATUS.
           05  WS-CLAIM-FILE-STATUS        PIC XX.
           05  WS-POLICY-FILE-STATUS       PIC XX.
       
       01  WS-COUNTERS.
           05  WS-CLAIMS-PROCESSED         PIC 9(07) VALUE ZERO.
           05  WS-CLAIMS-APPROVED          PIC 9(07) VALUE ZERO.
           05  WS-CLAIMS-DENIED            PIC 9(07) VALUE ZERO.
           05  WS-CLAIMS-PENDING           PIC 9(07) VALUE ZERO.
           05  WS-CLAIMS-ERROR             PIC 9(07) VALUE ZERO.
       
       01  WS-AMOUNTS.
           05  WS-TOTAL-CLAIMED            PIC 9(11)V99 VALUE ZERO.
           05  WS-TOTAL-APPROVED           PIC 9(11)V99 VALUE ZERO.
           05  WS-TOTAL-PAID               PIC 9(11)V99 VALUE ZERO.
           05  WS-CALCULATED-AMOUNT        PIC 9(09)V99 VALUE ZERO.
           05  WS-DEDUCTIBLE-REMAINING     PIC 9(07)V99 VALUE ZERO.
           05  WS-OOP-REMAINING            PIC 9(07)V99 VALUE ZERO.
       
       01  WS-FLAGS.
           05  WS-EOF-FLAG                 PIC X VALUE 'N'.
               88  EOF-REACHED             VALUE 'Y'.
           05  WS-VALID-CLAIM-FLAG         PIC X VALUE 'Y'.
               88  CLAIM-IS-VALID          VALUE 'Y'.
               88  CLAIM-IS-INVALID        VALUE 'N'.
           05  WS-POLICY-FOUND-FLAG        PIC X VALUE 'N'.
               88  POLICY-FOUND            VALUE 'Y'.
               88  POLICY-NOT-FOUND        VALUE 'N'.
           05  WS-FRAUD-FLAG               PIC X VALUE 'N'.
               88  FRAUD-DETECTED          VALUE 'Y'.
       
       01  WS-DATES.
           05  WS-CURRENT-DATE.
               10  WS-CURR-YEAR            PIC 9(04).
               10  WS-CURR-MONTH           PIC 9(02).
               10  WS-CURR-DAY             PIC 9(02).
           05  WS-CURRENT-TIME.
               10  WS-CURR-HOUR            PIC 9(02).
               10  WS-CURR-MINUTE          PIC 9(02).
               10  WS-CURR-SECOND          PIC 9(02).
       
       01  WS-WORK-FIELDS.
           05  WS-RETURN-CODE              PIC S9(04) COMP VALUE ZERO.
           05  WS-ERROR-MESSAGE            PIC X(100).
           05  WS-POLICY-KEY               PIC X(20).
           05  WS-CLAIM-AGE-DAYS           PIC 9(05) VALUE ZERO.
           05  WS-PROVIDER-RATING          PIC 9(03) VALUE ZERO.
       
      * HARDCODED BUSINESS RULES (TODO: MOVE TO CONFIG - DAVE 2015)
       01  WS-BUSINESS-RULES.
           05  WS-MAX-CLAIM-AMOUNT         PIC 9(09)V99 VALUE 999999.99.
           05  WS-MIN-CLAIM-AMOUNT         PIC 9(05)V99 VALUE 10.00.
           05  WS-FRAUD-THRESHOLD          PIC 9(07)V99 VALUE 50000.00.
           05  WS-MAX-CLAIM-AGE-DAYS       PIC 9(03) VALUE 365.
           05  WS-AUTO-APPROVE-LIMIT       PIC 9(07)V99 VALUE 500.00.
      *    THESE VALUES SHOULD BE IN A TABLE - MIKE 2019
       
       01  WS-VALIDATION-RESULTS.
           05  WS-VAL-POLICY-STATUS        PIC X VALUE 'P'.
      *        P=PASS F=FAIL W=WARNING
           05  WS-VAL-AMOUNT-STATUS        PIC X VALUE 'P'.
           05  WS-VAL-DATE-STATUS          PIC X VALUE 'P'.
           05  WS-VAL-PROVIDER-STATUS      PIC X VALUE 'P'.
           05  WS-VAL-DIAGNOSIS-STATUS     PIC X VALUE 'P'.
           05  WS-VAL-PROCEDURE-STATUS     PIC X VALUE 'P'.
       
      * LEGACY FIELDS - DO NOT USE (KEPT FOR COMPATIBILITY)
       01  WS-LEGACY-FIELDS.
           05  WS-LEGASYS-INTERFACE-FLAG   PIC X VALUE 'N'.
           05  WS-LEGASYS-RESPONSE-CODE    PIC XX VALUE SPACES.
           05  WS-OLD-SYSTEM-ID            PIC X(20) VALUE SPACES.
      *    LEGASYS WAS DECOMMISSIONED IN 2019 - MIKE
      
       PROCEDURE DIVISION.
       
       0000-MAIN-PROCESS.
           PERFORM 1000-INITIALIZE
           PERFORM 2000-PROCESS-CLAIMS
               UNTIL EOF-REACHED
           PERFORM 9000-TERMINATE
           STOP RUN.
       
       1000-INITIALIZE.
      *    INITIALIZATION ROUTINE
           DISPLAY '*** CLMPRC01 - CLAIM PROCESSING STARTED ***'
           ACCEPT WS-CURRENT-DATE FROM DATE YYYYMMDD
           ACCEPT WS-CURRENT-TIME FROM TIME
           
           OPEN INPUT CLAIM-FILE
           IF WS-CLAIM-FILE-STATUS NOT = '00'
               DISPLAY 'ERROR OPENING CLAIM FILE: '
                   WS-CLAIM-FILE-STATUS
               MOVE 16 TO RETURN-CODE
               STOP RUN
           END-IF
           
           OPEN I-O POLICY-FILE
           IF WS-POLICY-FILE-STATUS NOT = '00'
               DISPLAY 'ERROR OPENING POLICY FILE: '
                   WS-POLICY-FILE-STATUS
               MOVE 16 TO RETURN-CODE
               STOP RUN
           END-IF
           
           DISPLAY 'FILES OPENED SUCCESSFULLY'
           DISPLAY 'PROCESSING DATE: ' WS-CURRENT-DATE
           .
       
       2000-PROCESS-CLAIMS.
      *    MAIN PROCESSING LOOP
           PERFORM 2100-READ-CLAIM
           IF NOT EOF-REACHED
               PERFORM 2200-VALIDATE-CLAIM
               IF CLAIM-IS-VALID
                   PERFORM 2300-LOOKUP-POLICY
                   IF POLICY-FOUND
                       PERFORM 2400-CALCULATE-BENEFITS
                       PERFORM 2500-CHECK-FRAUD
                       IF NOT FRAUD-DETECTED
                           PERFORM 2600-DETERMINE-STATUS
                           PERFORM 2700-UPDATE-CLAIM
                       ELSE
                           PERFORM 2800-HANDLE-FRAUD
                       END-IF
                   ELSE
                       PERFORM 2900-HANDLE-NO-POLICY
                   END-IF
               ELSE
                   PERFORM 3000-HANDLE-INVALID-CLAIM
               END-IF
               ADD 1 TO WS-CLAIMS-PROCESSED
           END-IF
           .
       
       2100-READ-CLAIM.
      *    READ NEXT CLAIM RECORD
           READ CLAIM-FILE
               AT END
                   SET EOF-REACHED TO TRUE
               NOT AT END
                   CONTINUE
           END-READ
           .
       
       2200-VALIDATE-CLAIM.
      *    VALIDATE CLAIM DATA
           SET CLAIM-IS-VALID TO TRUE
           
      *    CHECK CLAIM ID
           IF CLM-ID = SPACES OR CLM-ID = LOW-VALUES
               SET CLAIM-IS-INVALID TO TRUE
               MOVE 'INVALID CLAIM ID' TO WS-ERROR-MESSAGE
               GO TO 2200-EXIT
           END-IF
           
      *    CHECK CLAIM AMOUNT
           IF CLM-AMT < WS-MIN-CLAIM-AMOUNT OR
              CLM-AMT > WS-MAX-CLAIM-AMOUNT
               SET CLAIM-IS-INVALID TO TRUE
               MOVE 'CLAIM AMOUNT OUT OF RANGE' TO WS-ERROR-MESSAGE
               GO TO 2200-EXIT
           END-IF
           
      *    CHECK CLAIM DATE
           PERFORM 2210-VALIDATE-CLAIM-DATE
           IF WS-VAL-DATE-STATUS = 'F'
               SET CLAIM-IS-INVALID TO TRUE
               MOVE 'INVALID CLAIM DATE' TO WS-ERROR-MESSAGE
               GO TO 2200-EXIT
           END-IF
           
      *    CHECK PROVIDER INFO
           IF PROV-ID = SPACES OR PROV-NPI = ZERO
               SET CLAIM-IS-INVALID TO TRUE
               MOVE 'INVALID PROVIDER INFO' TO WS-ERROR-MESSAGE
               GO TO 2200-EXIT
           END-IF
           
      *    TODO: ADD MORE VALIDATION HERE - SARAH 2021
      *    - VALIDATE DIAGNOSIS CODES
      *    - VALIDATE PROCEDURE CODES  
      *    - CHECK FOR DUPLICATE CLAIMS
      *    - VALIDATE MEMBER ELIGIBILITY
           
       2200-EXIT.
           EXIT.
       
       2210-VALIDATE-CLAIM-DATE.
      *    VALIDATE CLAIM DATE IS NOT TOO OLD
           COMPUTE WS-CLAIM-AGE-DAYS = 
               FUNCTION INTEGER-OF-DATE(WS-CURRENT-DATE) -
               FUNCTION INTEGER-OF-DATE(CLMT-DT)
           
           IF WS-CLAIM-AGE-DAYS > WS-MAX-CLAIM-AGE-DAYS
               MOVE 'F' TO WS-VAL-DATE-STATUS
           ELSE
               MOVE 'P' TO WS-VAL-DATE-STATUS
           END-IF
           .
       
       2300-LOOKUP-POLICY.
      *    LOOKUP POLICY RECORD
           MOVE CLMT-POL-NUM TO WS-POLICY-KEY
           MOVE WS-POLICY-KEY TO POLICY-NUMBER
           
           READ POLICY-FILE
               INVALID KEY
                   SET POLICY-NOT-FOUND TO TRUE
               NOT INVALID KEY
                   SET POLICY-FOUND TO TRUE
                   PERFORM 2310-VALIDATE-POLICY-STATUS
           END-READ
           .
       
       2310-VALIDATE-POLICY-STATUS.
      *    CHECK IF POLICY IS ACTIVE
           IF POLICY-STATUS = 'ACTIVE'
               MOVE 'P' TO WS-VAL-POLICY-STATUS
           ELSE
               MOVE 'F' TO WS-VAL-POLICY-STATUS
               SET CLAIM-IS-INVALID TO TRUE
               MOVE 'POLICY NOT ACTIVE' TO WS-ERROR-MESSAGE
           END-IF
           
      *    CHECK POLICY DATES
           IF CLMT-DT < POLICY-EFFECTIVE-DATE OR
              CLMT-DT > POLICY-EXPIRY-DATE
               MOVE 'F' TO WS-VAL-POLICY-STATUS
               SET CLAIM-IS-INVALID TO TRUE
               MOVE 'CLAIM DATE OUTSIDE POLICY PERIOD' 
                   TO WS-ERROR-MESSAGE
           END-IF
           .
       
       2400-CALCULATE-BENEFITS.
      *    CALCULATE BENEFIT AMOUNTS
      *    THIS IS WHERE THE MAGIC HAPPENS - DAVE 2009
           
      *    CALCULATE DEDUCTIBLE REMAINING
           COMPUTE WS-DEDUCTIBLE-REMAINING =
               ANNUAL-DEDUCTIBLE - DEDUCTIBLE-MET-YTD
           
           IF WS-DEDUCTIBLE-REMAINING < ZERO
               MOVE ZERO TO WS-DEDUCTIBLE-REMAINING
           END-IF
           
      *    CALCULATE OUT OF POCKET REMAINING
           COMPUTE WS-OOP-REMAINING =
               OUT-OF-POCKET-MAX - OUT-OF-POCKET-MET-YTD
           
           IF WS-OOP-REMAINING < ZERO
               MOVE ZERO TO WS-OOP-REMAINING
           END-IF
           
      *    APPLY DEDUCTIBLE
           IF WS-DEDUCTIBLE-REMAINING > ZERO
               IF CLM-AMT <= WS-DEDUCTIBLE-REMAINING
                   MOVE ZERO TO WS-CALCULATED-AMOUNT
                   MOVE CLM-AMT TO CLM-DED
               ELSE
                   COMPUTE WS-CALCULATED-AMOUNT =
                       CLM-AMT - WS-DEDUCTIBLE-REMAINING
                   MOVE WS-DEDUCTIBLE-REMAINING TO CLM-DED
               END-IF
           ELSE
               MOVE CLM-AMT TO WS-CALCULATED-AMOUNT
               MOVE ZERO TO CLM-DED
           END-IF
           
      *    APPLY COINSURANCE
           IF WS-CALCULATED-AMOUNT > ZERO
               COMPUTE WS-CALCULATED-AMOUNT =
                   WS-CALCULATED-AMOUNT * 
                   (COINSURANCE-PERCENT / 100)
           END-IF
           
      *    APPLY COPAY (IF APPLICABLE)
      *    TODO: THIS LOGIC IS WRONG FOR SOME CLAIM TYPES - MIKE 2019
           EVALUATE CLM-TP
               WHEN 'MED'
                   IF COPAY-PRIMARY-CARE > ZERO
                       COMPUTE WS-CALCULATED-AMOUNT =
                           WS-CALCULATED-AMOUNT - COPAY-PRIMARY-CARE
                       MOVE COPAY-PRIMARY-CARE TO CLM-COPAY
                   END-IF
               WHEN 'HOS'
                   IF COPAY-EMERGENCY > ZERO
                       COMPUTE WS-CALCULATED-AMOUNT =
                           WS-CALCULATED-AMOUNT - COPAY-EMERGENCY
                       MOVE COPAY-EMERGENCY TO CLM-COPAY
                   END-IF
               WHEN OTHER
                   MOVE ZERO TO CLM-COPAY
           END-EVALUATE
           
      *    CHECK OUT OF POCKET MAX
           IF WS-CALCULATED-AMOUNT > WS-OOP-REMAINING
               MOVE WS-OOP-REMAINING TO WS-CALCULATED-AMOUNT
           END-IF
           
      *    FINAL APPROVED AMOUNT
           IF WS-CALCULATED-AMOUNT < ZERO
               MOVE ZERO TO WS-CALCULATED-AMOUNT
           END-IF
           
           MOVE WS-CALCULATED-AMOUNT TO CLM-APPR-AMT
           
      *    TODO: THIS CALCULATION DOESN'T HANDLE ALL EDGE CASES
      *    SEE JIRA NS-2891 FOR DETAILS - DAVE 2015
           .
       
       2500-CHECK-FRAUD.
      *    FRAUD DETECTION LOGIC (BASIC)
      *    TODO: INTEGRATE WITH FRAUD DETECTION SYSTEM - MIKE 2018
           
           SET FRAUD-DETECTED TO FALSE
           
      *    CHECK FOR EXCESSIVE AMOUNT
           IF CLM-AMT > WS-FRAUD-THRESHOLD
               SET FRAUD-DETECTED TO TRUE
               MOVE 'AMOUNT EXCEEDS FRAUD THRESHOLD' 
                   TO WS-ERROR-MESSAGE
               GO TO 2500-EXIT
           END-IF
           
      *    CHECK FOR DUPLICATE CLAIMS (SIMPLIFIED)
      *    TODO: IMPLEMENT PROPER DUPLICATE CHECK - SARAH 2021
           
      *    CHECK PROVIDER RATING
      *    TODO: LOOKUP PROVIDER IN FRAUD DATABASE - MIKE 2018
           
       2500-EXIT.
           EXIT.
       
       2600-DETERMINE-STATUS.
      *    DETERMINE FINAL CLAIM STATUS
           
           IF CLM-APPR-AMT <= WS-AUTO-APPROVE-LIMIT
      *        AUTO-APPROVE SMALL CLAIMS
               MOVE '03' TO CLM-STS
               ADD 1 TO WS-CLAIMS-APPROVED
               ADD CLM-APPR-AMT TO WS-TOTAL-APPROVED
           ELSE
      *        SEND TO MANUAL REVIEW
               MOVE '02' TO CLM-STS
               ADD 1 TO WS-CLAIMS-PENDING
           END-IF
           
      *    SET PROCESSING DATE
           MOVE WS-CURRENT-DATE TO CLM-PROC-DT
           .
       
       2700-UPDATE-CLAIM.
      *    UPDATE CLAIM RECORD
      *    TODO: IMPLEMENT ACTUAL UPDATE LOGIC - DAVE 2015
      *    FOR NOW JUST COUNT IT
           
           ADD CLM-AMT TO WS-TOTAL-CLAIMED
           
           DISPLAY 'CLAIM PROCESSED: ' CLM-ID
           DISPLAY '  CLAIMED: ' CLM-AMT
           DISPLAY '  APPROVED: ' CLM-APPR-AMT
           DISPLAY '  STATUS: ' CLM-STS
           .
       
       2800-HANDLE-FRAUD.
      *    HANDLE FRAUDULENT CLAIMS
           MOVE '10' TO CLM-STS
           MOVE 'FRAUD DETECTED' TO ADJ-RSN
           ADD 1 TO WS-CLAIMS-DENIED
           
           DISPLAY 'FRAUD DETECTED: ' CLM-ID
           DISPLAY '  REASON: ' WS-ERROR-MESSAGE
           
      *    TODO: SEND TO FRAUD INVESTIGATION TEAM - MIKE 2018
           .
       
       2900-HANDLE-NO-POLICY.
      *    HANDLE CLAIMS WITH NO POLICY FOUND
           MOVE '04' TO CLM-STS
           MOVE 'POLICY NOT FOUND' TO ADJ-RSN
           ADD 1 TO WS-CLAIMS-DENIED
           
           DISPLAY 'POLICY NOT FOUND: ' CLMT-POL-NUM
           .
       
       3000-HANDLE-INVALID-CLAIM.
      *    HANDLE INVALID CLAIMS
           MOVE '04' TO CLM-STS
           MOVE WS-ERROR-MESSAGE TO ADJ-RSN
           ADD 1 TO WS-CLAIMS-ERROR
           
           DISPLAY 'INVALID CLAIM: ' CLM-ID
           DISPLAY '  ERROR: ' WS-ERROR-MESSAGE
           .
       
      ******************************************************************
      * DEAD CODE SECTION - DO NOT REMOVE (DAVE 2016)
      * KEEPING THIS IN CASE WE NEED TO REVERT TO OLD LOGIC
      ******************************************************************
       
       8000-OLD-LEGASYS-INTERFACE.
      *    THIS WAS USED TO CALL LEGASYS SYSTEM
      *    LEGASYS DECOMMISSIONED 2019 BUT KEEPING CODE JUST IN CASE
      *    - MIKE 2019
           
           MOVE 'Y' TO WS-LEGASYS-INTERFACE-FLAG
           
      *    CALL 'LEGASYS' USING CLM-ID WS-LEGASYS-RESPONSE-CODE
      *    
      *    IF WS-LEGASYS-RESPONSE-CODE = '00'
      *        DISPLAY 'LEGASYS CALL SUCCESSFUL'
      *    ELSE
      *        DISPLAY 'LEGASYS CALL FAILED: ' 
      *            WS-LEGASYS-RESPONSE-CODE
      *    END-IF
           .
       
       8100-OLD-CALCULATION-LOGIC.
      *    OLD BENEFIT CALCULATION - REPLACED 2015
      *    KEEPING FOR REFERENCE - DAVE 2015
           
      *    COMPUTE CLM-APPR-AMT = CLM-AMT * 0.80
      *    
      *    IF CLM-APPR-AMT > 10000
      *        COMPUTE CLM-APPR-AMT = CLM-APPR-AMT * 0.90
      *    END-IF
           .
       
      ******************************************************************
      * END OF DEAD CODE SECTION
      ******************************************************************
       
       9000-TERMINATE.
      *    CLEANUP AND TERMINATION
           CLOSE CLAIM-FILE
           CLOSE POLICY-FILE
           
           DISPLAY '*** CLMPRC01 - PROCESSING COMPLETE ***'
           DISPLAY 'TOTAL CLAIMS PROCESSED: ' WS-CLAIMS-PROCESSED
           DISPLAY 'CLAIMS APPROVED: ' WS-CLAIMS-APPROVED
           DISPLAY 'CLAIMS DENIED: ' WS-CLAIMS-DENIED
           DISPLAY 'CLAIMS PENDING: ' WS-CLAIMS-PENDING
           DISPLAY 'CLAIMS WITH ERRORS: ' WS-CLAIMS-ERROR
           DISPLAY 'TOTAL CLAIMED AMOUNT: ' WS-TOTAL-CLAIMED
           DISPLAY 'TOTAL APPROVED AMOUNT: ' WS-TOTAL-APPROVED
           
           IF WS-CLAIMS-ERROR > ZERO
               MOVE 4 TO RETURN-CODE
           ELSE
               MOVE ZERO TO RETURN-CODE
           END-IF
           .

      *> Made with Bob
