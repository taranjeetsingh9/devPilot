       IDENTIFICATION DIVISION.
       PROGRAM-ID. CLMVAL02.
      ******************************************************************
      * CLAIM VALIDATION PROGRAM - CLMVAL02
      * AUTHOR: SARAH CHEN - 2017
      * LAST MODIFIED: SARAH CHEN - 2021
      *
      * PURPOSE: VALIDATE CLAIM DATA BEFORE PROCESSING
      *
      * NOTE: THIS PROGRAM WAS CREATED INDEPENDENTLY OF CLMPRC01
      *       BECAUSE SARAH DIDN'T KNOW DAVE ALREADY HAD VALIDATION
      *       LOGIC IN CLMPRC01. NOW WE HAVE TWO PROGRAMS DOING
      *       SIMILAR THINGS BUT SLIGHTLY DIFFERENT. NOBODY HAS
      *       TIME TO CONSOLIDATE THEM. - MIKE 2019
      *
      * CALLED BY: CLMAPI, WEB SERVICES, BATCH VALIDATION JOBS
      *
      * REVISION HISTORY:
      * 2017-09-12 SARAH  - INITIAL VERSION
      * 2018-03-15 SARAH  - ADDED ICD-10 VALIDATION
      * 2019-11-20 MIKE   - REMOVED LEGASYS CALLS (AGAIN)
      * 2020-06-08 SARAH  - ADDED CPT CODE VALIDATION
      * 2021-08-14 SARAH  - FIXED DATE VALIDATION BUG
      *
      * TODO: MERGE WITH CLMPRC01 VALIDATION - MIKE 2019
      * TODO: THIS IS STILL NOT DONE - SARAH 2021
      ******************************************************************
       
       ENVIRONMENT DIVISION.
       CONFIGURATION SECTION.
       SOURCE-COMPUTER. IBM-MAINFRAME.
       OBJECT-COMPUTER. IBM-MAINFRAME.
       
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       
       01  WS-VALIDATION-FLAGS.
           05  WS-OVERALL-VALID-FLAG       PIC X VALUE 'Y'.
               88  ALL-VALIDATIONS-PASS    VALUE 'Y'.
               88  VALIDATION-FAILED       VALUE 'N'.
           05  WS-CLAIM-ID-VALID           PIC X VALUE 'Y'.
           05  WS-AMOUNT-VALID             PIC X VALUE 'Y'.
           05  WS-DATE-VALID               PIC X VALUE 'Y'.
           05  WS-PROVIDER-VALID           PIC X VALUE 'Y'.
           05  WS-DIAGNOSIS-VALID          PIC X VALUE 'Y'.
           05  WS-PROCEDURE-VALID          PIC X VALUE 'Y'.
           05  WS-MEMBER-VALID             PIC X VALUE 'Y'.
       
       01  WS-ERROR-CODES.
           05  WS-ERROR-COUNT              PIC 9(03) VALUE ZERO.
           05  WS-ERROR-TABLE OCCURS 20 TIMES.
               10  WS-ERROR-CODE           PIC X(05).
               10  WS-ERROR-DESC           PIC X(50).
       
       01  WS-VALIDATION-LIMITS.
      *    THESE ARE DIFFERENT FROM CLMPRC01 BECAUSE SARAH
      *    DIDN'T KNOW WHAT VALUES DAVE USED - MIKE 2019
           05  WS-MIN-AMOUNT               PIC 9(05)V99 VALUE 5.00.
           05  WS-MAX-AMOUNT               PIC 9(09)V99 VALUE 999999.99.
           05  WS-MAX-DAYS-OLD             PIC 9(03) VALUE 180.
      *    NOTE: CLMPRC01 USES 365 DAYS - INCONSISTENT!
           05  WS-MIN-CLAIM-ID-LEN         PIC 9(02) VALUE 10.
       
       01  WS-WORK-AREAS.
           05  WS-CURRENT-DATE-NUM         PIC 9(08).
           05  WS-CLAIM-DATE-NUM           PIC 9(08).
           05  WS-DATE-DIFF                PIC S9(05) COMP.
           05  WS-TEMP-AMOUNT              PIC 9(09)V99.
           05  WS-LOOP-INDEX               PIC 9(02).
           05  WS-CHAR-INDEX               PIC 9(02).
           05  WS-TEMP-CHAR                PIC X.
       
       01  WS-LEGASYS-FIELDS.
      *    LEGACY SYSTEM INTERFACE - NO LONGER USED
      *    LEGASYS WAS DECOMMISSIONED IN 2019
      *    BUT SARAH DIDN'T KNOW SO SHE KEPT CALLING IT UNTIL 2020
      *    - MIKE 2020
           05  WS-LEGASYS-ENABLED          PIC X VALUE 'N'.
           05  WS-LEGASYS-VALIDATION-CODE  PIC XX VALUE SPACES.
           05  WS-LEGASYS-ERROR-MSG        PIC X(100) VALUE SPACES.
       
       01  WS-ICD10-VALIDATION.
      *    ICD-10 CODE VALIDATION (SIMPLIFIED)
           05  WS-ICD10-VALID-FLAG         PIC X VALUE 'Y'.
           05  WS-ICD10-CODE-LEN           PIC 9(02).
           05  WS-ICD10-FIRST-CHAR         PIC X.
       
       01  WS-CPT-VALIDATION.
      *    CPT CODE VALIDATION (SIMPLIFIED)
           05  WS-CPT-VALID-FLAG           PIC X VALUE 'Y'.
           05  WS-CPT-CODE-LEN             PIC 9(02).
       
       LINKAGE SECTION.
       01  LS-CLAIM-RECORD.
           COPY CLMCPY.
       
       01  LS-VALIDATION-RESULT.
           05  LS-VALID-FLAG               PIC X.
           05  LS-ERROR-COUNT              PIC 9(03).
           05  LS-ERROR-MESSAGE            PIC X(200).
       
       PROCEDURE DIVISION USING LS-CLAIM-RECORD
                                LS-VALIDATION-RESULT.
       
       0000-MAIN-VALIDATION.
           PERFORM 1000-INITIALIZE
           PERFORM 2000-VALIDATE-CLAIM-ID
           PERFORM 3000-VALIDATE-AMOUNTS
           PERFORM 4000-VALIDATE-DATES
           PERFORM 5000-VALIDATE-PROVIDER
           PERFORM 6000-VALIDATE-DIAGNOSIS-CODES
           PERFORM 7000-VALIDATE-PROCEDURE-CODES
           PERFORM 8000-VALIDATE-MEMBER-INFO
           PERFORM 9000-FINALIZE
           GOBACK.
       
       1000-INITIALIZE.
      *    INITIALIZE VALIDATION FLAGS
           MOVE 'Y' TO WS-OVERALL-VALID-FLAG
           MOVE 'Y' TO WS-CLAIM-ID-VALID
           MOVE 'Y' TO WS-AMOUNT-VALID
           MOVE 'Y' TO WS-DATE-VALID
           MOVE 'Y' TO WS-PROVIDER-VALID
           MOVE 'Y' TO WS-DIAGNOSIS-VALID
           MOVE 'Y' TO WS-PROCEDURE-VALID
           MOVE 'Y' TO WS-MEMBER-VALID
           MOVE ZERO TO WS-ERROR-COUNT
           
           ACCEPT WS-CURRENT-DATE-NUM FROM DATE YYYYMMDD
           .
       
       2000-VALIDATE-CLAIM-ID.
      *    VALIDATE CLAIM ID FORMAT AND LENGTH
           IF CLM-ID = SPACES OR CLM-ID = LOW-VALUES
               MOVE 'N' TO WS-CLAIM-ID-VALID
               PERFORM 2100-ADD-ERROR
                   'E001' 'CLAIM ID IS BLANK OR INVALID'
               GO TO 2000-EXIT
           END-IF
           
      *    CHECK MINIMUM LENGTH
           MOVE ZERO TO WS-CHAR-INDEX
           INSPECT CLM-ID TALLYING WS-CHAR-INDEX
               FOR CHARACTERS BEFORE INITIAL SPACE
           
           IF WS-CHAR-INDEX < WS-MIN-CLAIM-ID-LEN
               MOVE 'N' TO WS-CLAIM-ID-VALID
               PERFORM 2100-ADD-ERROR
                   'E002' 'CLAIM ID TOO SHORT'
           END-IF
           
      *    TODO: ADD MORE CLAIM ID VALIDATION
      *    - CHECK FORMAT (SHOULD BE CLM-YYYY-NNNNNN)
      *    - VALIDATE YEAR PORTION
      *    - CHECK FOR SPECIAL CHARACTERS
      *    SARAH 2021
           
       2000-EXIT.
           EXIT.
       
       2100-ADD-ERROR.
      *    ADD ERROR TO ERROR TABLE
           ADD 1 TO WS-ERROR-COUNT
           IF WS-ERROR-COUNT <= 20
               MOVE WS-ERROR-CODE TO 
                   WS-ERROR-CODE(WS-ERROR-COUNT)
               MOVE WS-ERROR-DESC TO
                   WS-ERROR-DESC(WS-ERROR-COUNT)
           END-IF
           MOVE 'N' TO WS-OVERALL-VALID-FLAG
           .
       
       3000-VALIDATE-AMOUNTS.
      *    VALIDATE CLAIM AMOUNTS
           
      *    CHECK CLAIMED AMOUNT
           IF CLM-AMT <= ZERO
               MOVE 'N' TO WS-AMOUNT-VALID
               PERFORM 2100-ADD-ERROR
                   'E010' 'CLAIM AMOUNT MUST BE GREATER THAN ZERO'
               GO TO 3000-EXIT
           END-IF
           
           IF CLM-AMT < WS-MIN-AMOUNT
               MOVE 'N' TO WS-AMOUNT-VALID
               PERFORM 2100-ADD-ERROR
                   'E011' 'CLAIM AMOUNT BELOW MINIMUM'
               GO TO 3000-EXIT
           END-IF
           
           IF CLM-AMT > WS-MAX-AMOUNT
               MOVE 'N' TO WS-AMOUNT-VALID
               PERFORM 2100-ADD-ERROR
                   'E012' 'CLAIM AMOUNT EXCEEDS MAXIMUM'
               GO TO 3000-EXIT
           END-IF
           
      *    VALIDATE DEDUCTIBLE
           IF CLM-DED < ZERO
               MOVE 'N' TO WS-AMOUNT-VALID
               PERFORM 2100-ADD-ERROR
                   'E013' 'DEDUCTIBLE CANNOT BE NEGATIVE'
           END-IF
           
      *    VALIDATE COPAY
           IF CLM-COPAY < ZERO
               MOVE 'N' TO WS-AMOUNT-VALID
               PERFORM 2100-ADD-ERROR
                   'E014' 'COPAY CANNOT BE NEGATIVE'
           END-IF
           
      *    CHECK APPROVED AMOUNT VS CLAIMED
      *    NOTE: THIS CHECK IS DIFFERENT FROM CLMPRC01
      *    SARAH THINKS APPROVED CAN'T EXCEED CLAIMED
      *    DAVE ALLOWS IT IN SOME CASES - MIKE 2019
           IF CLM-APPR-AMT > CLM-AMT
               MOVE 'N' TO WS-AMOUNT-VALID
               PERFORM 2100-ADD-ERROR
                   'E015' 'APPROVED AMOUNT EXCEEDS CLAIMED AMOUNT'
           END-IF
           
       3000-EXIT.
           EXIT.
       
       4000-VALIDATE-DATES.
      *    VALIDATE CLAIM DATES
           
      *    CHECK CLAIM DATE IS NOT ZERO
           IF CLMT-DT = ZERO
               MOVE 'N' TO WS-DATE-VALID
               PERFORM 2100-ADD-ERROR
                   'E020' 'CLAIM DATE IS MISSING'
               GO TO 4000-EXIT
           END-IF
           
      *    CHECK CLAIM DATE IS NOT IN FUTURE
           IF CLMT-DT > WS-CURRENT-DATE-NUM
               MOVE 'N' TO WS-DATE-VALID
               PERFORM 2100-ADD-ERROR
                   'E021' 'CLAIM DATE CANNOT BE IN FUTURE'
               GO TO 4000-EXIT
           END-IF
           
      *    CHECK CLAIM IS NOT TOO OLD
           COMPUTE WS-DATE-DIFF =
               FUNCTION INTEGER-OF-DATE(WS-CURRENT-DATE-NUM) -
               FUNCTION INTEGER-OF-DATE(CLMT-DT)
           
           IF WS-DATE-DIFF > WS-MAX-DAYS-OLD
               MOVE 'N' TO WS-DATE-VALID
               PERFORM 2100-ADD-ERROR
                   'E022' 'CLAIM DATE IS TOO OLD'
           END-IF
           
      *    VALIDATE RECEIVED DATE
           IF CLM-RCV-DT NOT = ZERO
               IF CLM-RCV-DT < CLMT-DT
                   MOVE 'N' TO WS-DATE-VALID
                   PERFORM 2100-ADD-ERROR
                       'E023' 'RECEIVED DATE BEFORE CLAIM DATE'
               END-IF
           END-IF
           
       4000-EXIT.
           EXIT.
       
       5000-VALIDATE-PROVIDER.
      *    VALIDATE PROVIDER INFORMATION
           
      *    CHECK PROVIDER ID
           IF PROV-ID = SPACES OR PROV-ID = LOW-VALUES
               MOVE 'N' TO WS-PROVIDER-VALID
               PERFORM 2100-ADD-ERROR
                   'E030' 'PROVIDER ID IS MISSING'
               GO TO 5000-EXIT
           END-IF
           
      *    CHECK NPI NUMBER
           IF PROV-NPI = ZERO
               MOVE 'N' TO WS-PROVIDER-VALID
               PERFORM 2100-ADD-ERROR
                   'E031' 'PROVIDER NPI IS MISSING'
           END-IF
           
      *    VALIDATE NPI IS 10 DIGITS
      *    TODO: ADD PROPER NPI VALIDATION ALGORITHM - SARAH 2020
           
      *    CHECK PROVIDER NAME
           IF PROV-NAME = SPACES
               MOVE 'N' TO WS-PROVIDER-VALID
               PERFORM 2100-ADD-ERROR
                   'E032' 'PROVIDER NAME IS MISSING'
           END-IF
           
       5000-EXIT.
           EXIT.
       
       6000-VALIDATE-DIAGNOSIS-CODES.
      *    VALIDATE DIAGNOSIS CODES (ICD-10)
           
           MOVE 'Y' TO WS-DIAGNOSIS-VALID
           
      *    CHECK AT LEAST ONE DIAGNOSIS CODE EXISTS
           IF DIAG-CODE(1) = SPACES
               MOVE 'N' TO WS-DIAGNOSIS-VALID
               PERFORM 2100-ADD-ERROR
                   'E040' 'AT LEAST ONE DIAGNOSIS CODE REQUIRED'
               GO TO 6000-EXIT
           END-IF
           
      *    VALIDATE EACH DIAGNOSIS CODE
           PERFORM VARYING WS-LOOP-INDEX FROM 1 BY 1
               UNTIL WS-LOOP-INDEX > 5
               
               IF DIAG-CODE(WS-LOOP-INDEX) NOT = SPACES
                   PERFORM 6100-VALIDATE-ICD10-CODE
                   IF WS-ICD10-VALID-FLAG = 'N'
                       MOVE 'N' TO WS-DIAGNOSIS-VALID
                       PERFORM 2100-ADD-ERROR
                           'E041' 'INVALID ICD-10 CODE FORMAT'
                   END-IF
               END-IF
           END-PERFORM
           
       6000-EXIT.
           EXIT.
       
       6100-VALIDATE-ICD10-CODE.
      *    VALIDATE ICD-10 CODE FORMAT (SIMPLIFIED)
      *    REAL VALIDATION WOULD CHECK AGAINST ICD-10 TABLE
      *    TODO: IMPLEMENT FULL ICD-10 VALIDATION - SARAH 2018
           
           MOVE 'Y' TO WS-ICD10-VALID-FLAG
           
      *    CHECK LENGTH (3-8 CHARACTERS)
           MOVE ZERO TO WS-ICD10-CODE-LEN
           INSPECT DIAG-CODE(WS-LOOP-INDEX) TALLYING 
               WS-ICD10-CODE-LEN
               FOR CHARACTERS BEFORE INITIAL SPACE
           
           IF WS-ICD10-CODE-LEN < 3 OR WS-ICD10-CODE-LEN > 8
               MOVE 'N' TO WS-ICD10-VALID-FLAG
               GO TO 6100-EXIT
           END-IF
           
      *    CHECK FIRST CHARACTER IS LETTER
           MOVE DIAG-CODE(WS-LOOP-INDEX)(1:1) TO WS-ICD10-FIRST-CHAR
           IF WS-ICD10-FIRST-CHAR < 'A' OR WS-ICD10-FIRST-CHAR > 'Z'
               MOVE 'N' TO WS-ICD10-VALID-FLAG
           END-IF
           
       6100-EXIT.
           EXIT.
       
       7000-VALIDATE-PROCEDURE-CODES.
      *    VALIDATE PROCEDURE CODES (CPT/HCPCS)
           
           MOVE 'Y' TO WS-PROCEDURE-VALID
           
      *    CHECK AT LEAST ONE PROCEDURE CODE EXISTS
           IF PROC-CODE(1) = SPACES
               MOVE 'N' TO WS-PROCEDURE-VALID
               PERFORM 2100-ADD-ERROR
                   'E050' 'AT LEAST ONE PROCEDURE CODE REQUIRED'
               GO TO 7000-EXIT
           END-IF
           
      *    VALIDATE EACH PROCEDURE CODE
           PERFORM VARYING WS-LOOP-INDEX FROM 1 BY 1
               UNTIL WS-LOOP-INDEX > 10
               
               IF PROC-CODE(WS-LOOP-INDEX) NOT = SPACES
                   PERFORM 7100-VALIDATE-CPT-CODE
                   IF WS-CPT-VALID-FLAG = 'N'
                       MOVE 'N' TO WS-PROCEDURE-VALID
                       PERFORM 2100-ADD-ERROR
                           'E051' 'INVALID CPT CODE FORMAT'
                   END-IF
                   
      *            VALIDATE PROCEDURE AMOUNT
                   IF PROC-AMT(WS-LOOP-INDEX) <= ZERO
                       MOVE 'N' TO WS-PROCEDURE-VALID
                       PERFORM 2100-ADD-ERROR
                           'E052' 'PROCEDURE AMOUNT MUST BE POSITIVE'
                   END-IF
               END-IF
           END-PERFORM
           
       7000-EXIT.
           EXIT.
       
       7100-VALIDATE-CPT-CODE.
      *    VALIDATE CPT CODE FORMAT (SIMPLIFIED)
      *    REAL VALIDATION WOULD CHECK AGAINST CPT TABLE
      *    TODO: IMPLEMENT FULL CPT VALIDATION - SARAH 2020
           
           MOVE 'Y' TO WS-CPT-VALID-FLAG
           
      *    CHECK LENGTH (5 CHARACTERS FOR CPT)
           MOVE ZERO TO WS-CPT-CODE-LEN
           INSPECT PROC-CODE(WS-LOOP-INDEX) TALLYING 
               WS-CPT-CODE-LEN
               FOR CHARACTERS BEFORE INITIAL SPACE
           
           IF WS-CPT-CODE-LEN < 5
               MOVE 'N' TO WS-CPT-VALID-FLAG
           END-IF
           
      *    TODO: ADD MORE CPT VALIDATION
      *    - CHECK IF CODE IS NUMERIC OR ALPHANUMERIC
      *    - VALIDATE AGAINST CPT CODE TABLE
      *    - CHECK FOR VALID MODIFIERS
           .
       
       8000-VALIDATE-MEMBER-INFO.
      *    VALIDATE CLAIMANT/MEMBER INFORMATION
           
           MOVE 'Y' TO WS-MEMBER-VALID
           
      *    CHECK CLAIMANT ID
           IF CLMT-ID = SPACES
               MOVE 'N' TO WS-MEMBER-VALID
               PERFORM 2100-ADD-ERROR
                   'E060' 'CLAIMANT ID IS MISSING'
           END-IF
           
      *    CHECK POLICY NUMBER
           IF CLMT-POL-NUM = SPACES
               MOVE 'N' TO WS-MEMBER-VALID
               PERFORM 2100-ADD-ERROR
                   'E061' 'POLICY NUMBER IS MISSING'
           END-IF
           
      *    CHECK NAME FIELDS
           IF CLMT-FNAME = SPACES OR CLMT-LNAME = SPACES
               MOVE 'N' TO WS-MEMBER-VALID
               PERFORM 2100-ADD-ERROR
                   'E062' 'CLAIMANT NAME IS INCOMPLETE'
           END-IF
           
      *    CHECK DATE OF BIRTH
           IF CLMT-DOB = ZERO
               MOVE 'N' TO WS-MEMBER-VALID
               PERFORM 2100-ADD-ERROR
                   'E063' 'DATE OF BIRTH IS MISSING'
           END-IF
           
      *    TODO: ADD MORE MEMBER VALIDATION
      *    - VALIDATE SSN FORMAT (IF PROVIDED)
      *    - VALIDATE PHONE NUMBER FORMAT
      *    - VALIDATE EMAIL FORMAT
      *    - CHECK MEMBER ELIGIBILITY
      *    SARAH 2021
           .
       
       9000-FINALIZE.
      *    FINALIZE VALIDATION RESULTS
           
           IF WS-OVERALL-VALID-FLAG = 'Y'
               MOVE 'Y' TO LS-VALID-FLAG
               MOVE 'VALIDATION PASSED' TO LS-ERROR-MESSAGE
           ELSE
               MOVE 'N' TO LS-VALID-FLAG
               PERFORM 9100-BUILD-ERROR-MESSAGE
           END-IF
           
           MOVE WS-ERROR-COUNT TO LS-ERROR-COUNT
           .
       
       9100-BUILD-ERROR-MESSAGE.
      *    BUILD CONSOLIDATED ERROR MESSAGE
           MOVE SPACES TO LS-ERROR-MESSAGE
           STRING 'VALIDATION FAILED: '
                  WS-ERROR-COUNT
                  ' ERROR(S) FOUND. '
                  WS-ERROR-DESC(1)
               DELIMITED BY SIZE
               INTO LS-ERROR-MESSAGE
           END-STRING
           .
      
      ******************************************************************
      * LEGACY LEGASYS VALIDATION - NO LONGER USED
      * KEPT FOR HISTORICAL REFERENCE - SARAH 2020
      ******************************************************************
       
       X000-CALL-LEGASYS-VALIDATION.
      *    THIS USED TO CALL LEGASYS FOR ADDITIONAL VALIDATION
      *    LEGASYS DECOMMISSIONED 2019
      *    SARAH KEPT CALLING IT UNTIL MIKE TOLD HER TO STOP IN 2020
           
           IF WS-LEGASYS-ENABLED = 'Y'
      *        CALL 'LEGASYS-VAL' USING CLM-ID
      *            WS-LEGASYS-VALIDATION-CODE
      *            WS-LEGASYS-ERROR-MSG
      *        
      *        IF WS-LEGASYS-VALIDATION-CODE NOT = '00'
      *            MOVE 'N' TO WS-OVERALL-VALID-FLAG
      *            PERFORM 2100-ADD-ERROR
      *                'E999' WS-LEGASYS-ERROR-MSG
      *        END-IF
               CONTINUE
           END-IF
           .

      *> Made with Bob
