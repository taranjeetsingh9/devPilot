       IDENTIFICATION DIVISION.
       PROGRAM-ID. CLMAPI.
      ******************************************************************
      * CLAIM API INTERFACE - CLMAPI
      * AUTHOR: MIKE JOHNSON - 2016
      * LAST MODIFIED: SARAH CHEN - 2022
      *
      * PURPOSE: REST API INTERFACE FOR CLAIM OPERATIONS
      *
      * API CONTRACT VERSION: 2.1.0
      * LAST CONTRACT UPDATE: 2019-06-15
      * 
      * NOTE: THIS API CONTRACT IS 3 VERSIONS OUT OF DATE
      *       CURRENT VERSION SHOULD BE 3.2.1 AS OF 2022
      *       NOBODY UPDATED THIS COMMENT BLOCK - SARAH 2022
      *
      * DOWNSTREAM CONSUMERS (6 APPLICATIONS):
      * 1. BILLINGSYSTEM    - CALLS /SUBMIT_CLAIM, /GET_CLAIM_STATUS
      * 2. FRAUDDETECTION   - CALLS /GET_CLAIM_STATUS, /GET_API_HEALTH
      * 3. POLICYMANAGEMENT - CALLS /GET_POLICY_DETAILS, /SUBMIT_CLAIM
      * 4. CUSTOMERPORTAL   - CALLS ALL ENDPOINTS
      * 5. REPORTINGENGINE  - CALLS /GET_CLAIM_STATUS (BATCH)
      * 6. COMPLIANCECHECKER- CALLS /GET_CLAIM_STATUS, /GET_API_HEALTH
      *
      * ENDPOINTS:
      * - /SUBMIT_CLAIM       - SUBMIT NEW CLAIM
      * - /GET_CLAIM_STATUS   - RETRIEVE CLAIM STATUS
      * - /GET_API_HEALTH     - HEALTH CHECK
      * - /GET_POLICY_DETAILS - RETRIEVE POLICY INFO
      *
      * REVISION HISTORY:
      * 2016-04-10 MIKE   - INITIAL VERSION (API V1.0)
      * 2017-08-22 MIKE   - ADDED HEALTH CHECK (API V1.1)
      * 2018-11-15 SARAH  - ADDED POLICY ENDPOINT (API V2.0)
      * 2019-06-15 SARAH  - UPDATED ERROR CODES (API V2.1)
      * 2020-03-20 MIKE   - REMOVED LEGASYS INTEGRATION
      * 2022-01-10 SARAH  - ADDED LOGGING (API V3.0 - NOT DOCUMENTED)
      *
      * TODO: UPDATE API CONTRACT DOCUMENTATION - SARAH 2022
      * TODO: ADD AUTHENTICATION - MIKE 2020
      * TODO: IMPLEMENT RATE LIMITING - SARAH 2022
      * TODO: ADD API VERSIONING IN HEADERS - MIKE 2019
      ******************************************************************
       
       ENVIRONMENT DIVISION.
       CONFIGURATION SECTION.
       SOURCE-COMPUTER. IBM-MAINFRAME.
       OBJECT-COMPUTER. IBM-MAINFRAME.
       
       DATA DIVISION.
       WORKING-STORAGE SECTION.
       
       01  WS-API-INFO.
           05  WS-API-VERSION              PIC X(10) VALUE '2.1.0'.
      *        SHOULD BE 3.2.1 BUT NOBODY UPDATED IT - SARAH
           05  WS-API-NAME                 PIC X(30) 
               VALUE 'NOVASURE CLAIM API'.
           05  WS-API-STATUS               PIC X(10) VALUE 'ACTIVE'.
       
       01  WS-REQUEST-INFO.
           05  WS-ENDPOINT                 PIC X(30).
           05  WS-REQUEST-ID               PIC X(20).
           05  WS-CONSUMER-ID              PIC X(30).
           05  WS-REQUEST-TIMESTAMP        PIC X(26).
           05  WS-REQUEST-METHOD           PIC X(10).
      *        GET, POST, PUT, DELETE
       
       01  WS-RESPONSE-INFO.
           05  WS-RESPONSE-CODE            PIC 9(03).
      *        200=SUCCESS, 400=BAD REQUEST, 404=NOT FOUND
      *        500=INTERNAL ERROR, 503=SERVICE UNAVAILABLE
           05  WS-RESPONSE-MESSAGE         PIC X(100).
           05  WS-RESPONSE-TIMESTAMP       PIC X(26).
           05  WS-RESPONSE-TIME-MS         PIC 9(05).
       
       01  WS-HEALTH-CHECK.
           05  WS-HEALTH-STATUS            PIC X(10).
      *        HEALTHY, DEGRADED, DOWN
           05  WS-UPTIME-SECONDS           PIC 9(10).
           05  WS-TOTAL-REQUESTS           PIC 9(10).
           05  WS-SUCCESSFUL-REQUESTS      PIC 9(10).
           05  WS-FAILED-REQUESTS          PIC 9(10).
           05  WS-AVG-RESPONSE-TIME        PIC 9(05).
           05  WS-LAST-ERROR-TIME          PIC X(26).
       
       01  WS-COUNTERS.
           05  WS-SUBMIT-CLAIM-COUNT       PIC 9(10) VALUE ZERO.
           05  WS-GET-STATUS-COUNT         PIC 9(10) VALUE ZERO.
           05  WS-GET-HEALTH-COUNT         PIC 9(10) VALUE ZERO.
           05  WS-GET-POLICY-COUNT         PIC 9(10) VALUE ZERO.
           05  WS-ERROR-COUNT              PIC 9(10) VALUE ZERO.
       
       01  WS-TIMING.
           05  WS-START-TIME.
               10  WS-START-HOUR           PIC 9(02).
               10  WS-START-MINUTE         PIC 9(02).
               10  WS-START-SECOND         PIC 9(02).
               10  WS-START-MILLISEC       PIC 9(02).
           05  WS-END-TIME.
               10  WS-END-HOUR             PIC 9(02).
               10  WS-END-MINUTE           PIC 9(02).
               10  WS-END-SECOND           PIC 9(02).
               10  WS-END-MILLISEC         PIC 9(02).
       
       01  WS-VALIDATION-RESULT.
           05  WS-VALID-FLAG               PIC X.
           05  WS-ERROR-COUNT-VAL          PIC 9(03).
           05  WS-ERROR-MESSAGE-VAL        PIC X(200).
       
       01  WS-FLAGS.
           05  WS-CLAIM-FOUND-FLAG         PIC X VALUE 'N'.
               88  CLAIM-FOUND             VALUE 'Y'.
           05  WS-POLICY-FOUND-FLAG        PIC X VALUE 'N'.
               88  POLICY-FOUND            VALUE 'Y'.
           05  WS-VALIDATION-PASSED        PIC X VALUE 'N'.
               88  VALIDATION-OK           VALUE 'Y'.
       
       01  WS-LOG-ENTRY.
           05  WS-LOG-TIMESTAMP            PIC X(26).
           05  WS-LOG-LEVEL                PIC X(10).
      *        INFO, WARN, ERROR, DEBUG
           05  WS-LOG-ENDPOINT             PIC X(30).
           05  WS-LOG-CONSUMER             PIC X(30).
           05  WS-LOG-MESSAGE              PIC X(200).
           05  WS-LOG-RESPONSE-CODE        PIC 9(03).
           05  WS-LOG-RESPONSE-TIME        PIC 9(05).
       
      * CONSUMER-SPECIFIC HANDLING
       01  WS-CONSUMER-CONFIG.
           05  WS-BILLING-TIMEOUT          PIC 9(05) VALUE 5000.
           05  WS-FRAUD-TIMEOUT            PIC 9(05) VALUE 3000.
           05  WS-POLICY-TIMEOUT           PIC 9(05) VALUE 4000.
           05  WS-CUSTOMER-TIMEOUT         PIC 9(05) VALUE 6000.
           05  WS-REPORTING-TIMEOUT        PIC 9(05) VALUE 10000.
           05  WS-COMPLIANCE-TIMEOUT       PIC 9(05) VALUE 5000.
       
       LINKAGE SECTION.
       01  LS-REQUEST-DATA.
           05  LS-ENDPOINT                 PIC X(30).
           05  LS-CONSUMER-ID              PIC X(30).
           05  LS-REQUEST-PAYLOAD          PIC X(5000).
       
       01  LS-RESPONSE-DATA.
           05  LS-RESPONSE-CODE            PIC 9(03).
           05  LS-RESPONSE-MESSAGE         PIC X(100).
           05  LS-RESPONSE-PAYLOAD         PIC X(5000).
       
       01  LS-CLAIM-DATA.
           COPY CLMCPY.
       
       PROCEDURE DIVISION USING LS-REQUEST-DATA
                                LS-RESPONSE-DATA
                                LS-CLAIM-DATA.
       
       0000-MAIN-API-HANDLER.
      *    MAIN API REQUEST HANDLER
           PERFORM 1000-INITIALIZE-REQUEST
           PERFORM 1100-LOG-REQUEST
           PERFORM 1200-ROUTE-REQUEST
           PERFORM 9000-FINALIZE-RESPONSE
           GOBACK.
       
       1000-INITIALIZE-REQUEST.
      *    INITIALIZE REQUEST PROCESSING
           ACCEPT WS-REQUEST-TIMESTAMP FROM TIME
           MOVE FUNCTION CURRENT-DATE TO WS-LOG-TIMESTAMP
           MOVE LS-ENDPOINT TO WS-ENDPOINT
           MOVE LS-CONSUMER-ID TO WS-CONSUMER-ID
           
      *    GENERATE REQUEST ID (SIMPLIFIED)
           STRING 'REQ-' 
                  WS-REQUEST-TIMESTAMP
               DELIMITED BY SIZE
               INTO WS-REQUEST-ID
           END-STRING
           
      *    START TIMING
           ACCEPT WS-START-TIME FROM TIME
           .
       
       1100-LOG-REQUEST.
      *    LOG INCOMING REQUEST
           MOVE 'INFO' TO WS-LOG-LEVEL
           MOVE WS-ENDPOINT TO WS-LOG-ENDPOINT
           MOVE WS-CONSUMER-ID TO WS-LOG-CONSUMER
           STRING 'REQUEST RECEIVED: '
                  WS-REQUEST-ID
               DELIMITED BY SIZE
               INTO WS-LOG-MESSAGE
           END-STRING
           
           PERFORM 9100-WRITE-LOG
           .
       
       1200-ROUTE-REQUEST.
      *    ROUTE REQUEST TO APPROPRIATE HANDLER
           EVALUATE WS-ENDPOINT
               WHEN '/SUBMIT_CLAIM'
                   PERFORM 2000-HANDLE-SUBMIT-CLAIM
               WHEN '/GET_CLAIM_STATUS'
                   PERFORM 3000-HANDLE-GET-STATUS
               WHEN '/GET_API_HEALTH'
                   PERFORM 4000-HANDLE-HEALTH-CHECK
               WHEN '/GET_POLICY_DETAILS'
                   PERFORM 5000-HANDLE-GET-POLICY
               WHEN OTHER
                   PERFORM 8000-HANDLE-UNKNOWN-ENDPOINT
           END-EVALUATE
           .
       
       2000-HANDLE-SUBMIT-CLAIM.
      *    HANDLE CLAIM SUBMISSION
      *    CALLED BY: BILLINGSYSTEM, POLICYMANAGEMENT, CUSTOMERPORTAL
           
           ADD 1 TO WS-SUBMIT-CLAIM-COUNT
           
           MOVE 'INFO' TO WS-LOG-LEVEL
           MOVE 'PROCESSING CLAIM SUBMISSION' TO WS-LOG-MESSAGE
           PERFORM 9100-WRITE-LOG
           
      *    VALIDATE CLAIM DATA
           CALL 'CLMVAL02' USING LS-CLAIM-DATA
                                 WS-VALIDATION-RESULT
           
           IF WS-VALID-FLAG = 'Y'
               SET VALIDATION-OK TO TRUE
               PERFORM 2100-PROCESS-CLAIM
           ELSE
               PERFORM 2200-HANDLE-VALIDATION-ERROR
           END-IF
           .
       
       2100-PROCESS-CLAIM.
      *    PROCESS VALIDATED CLAIM
           
      *    CALL CLAIM PROCESSING PROGRAM
      *    TODO: IMPLEMENT ACTUAL CALL TO CLMPRC01 - MIKE 2020
      *    FOR NOW JUST RETURN SUCCESS
           
           MOVE 200 TO WS-RESPONSE-CODE
           MOVE 'CLAIM SUBMITTED SUCCESSFULLY' 
               TO WS-RESPONSE-MESSAGE
           
           STRING 'CLAIM_ID:'
                  CLM-ID
                  ',STATUS:PENDING'
               DELIMITED BY SIZE
               INTO LS-RESPONSE-PAYLOAD
           END-STRING
           
           MOVE 'INFO' TO WS-LOG-LEVEL
           MOVE 'CLAIM PROCESSED SUCCESSFULLY' TO WS-LOG-MESSAGE
           PERFORM 9100-WRITE-LOG
           .
       
       2200-HANDLE-VALIDATION-ERROR.
      *    HANDLE VALIDATION ERRORS
           MOVE 400 TO WS-RESPONSE-CODE
           MOVE 'VALIDATION FAILED' TO WS-RESPONSE-MESSAGE
           MOVE WS-ERROR-MESSAGE-VAL TO LS-RESPONSE-PAYLOAD
           
           ADD 1 TO WS-ERROR-COUNT
           
           MOVE 'ERROR' TO WS-LOG-LEVEL
           MOVE WS-ERROR-MESSAGE-VAL TO WS-LOG-MESSAGE
           PERFORM 9100-WRITE-LOG
           .
       
       3000-HANDLE-GET-STATUS.
      *    HANDLE GET CLAIM STATUS REQUEST
      *    CALLED BY: ALL CONSUMERS (MOST FREQUENTLY USED ENDPOINT)
           
           ADD 1 TO WS-GET-STATUS-COUNT
           
      *    EXTRACT CLAIM ID FROM REQUEST
      *    TODO: IMPLEMENT PROPER JSON PARSING - SARAH 2022
           
      *    LOOKUP CLAIM
      *    TODO: IMPLEMENT ACTUAL DATABASE LOOKUP - MIKE 2020
      *    FOR NOW RETURN MOCK DATA
           
           IF CLM-ID NOT = SPACES
               SET CLAIM-FOUND TO TRUE
               PERFORM 3100-RETURN-CLAIM-STATUS
           ELSE
               PERFORM 3200-HANDLE-CLAIM-NOT-FOUND
           END-IF
           .
       
       3100-RETURN-CLAIM-STATUS.
      *    RETURN CLAIM STATUS TO CONSUMER
           
           MOVE 200 TO WS-RESPONSE-CODE
           MOVE 'CLAIM STATUS RETRIEVED' TO WS-RESPONSE-MESSAGE
           
      *    BUILD RESPONSE PAYLOAD
      *    TODO: USE PROPER JSON FORMATTER - SARAH 2022
           STRING 'CLAIM_ID:'
                  CLM-ID
                  ',STATUS:'
                  CLM-STS
                  ',AMOUNT:'
                  CLM-AMT
                  ',APPROVED:'
                  CLM-APPR-AMT
               DELIMITED BY SIZE
               INTO LS-RESPONSE-PAYLOAD
           END-STRING
           .
       
       3200-HANDLE-CLAIM-NOT-FOUND.
      *    HANDLE CLAIM NOT FOUND
           MOVE 404 TO WS-RESPONSE-CODE
           MOVE 'CLAIM NOT FOUND' TO WS-RESPONSE-MESSAGE
           MOVE 'CLAIM_ID NOT FOUND IN SYSTEM' 
               TO LS-RESPONSE-PAYLOAD
           
           MOVE 'WARN' TO WS-LOG-LEVEL
           MOVE 'CLAIM NOT FOUND' TO WS-LOG-MESSAGE
           PERFORM 9100-WRITE-LOG
           .
       
       4000-HANDLE-HEALTH-CHECK.
      *    HANDLE API HEALTH CHECK
      *    CALLED BY: FRAUDDETECTION, COMPLIANCECHECKER, MONITORING
           
           ADD 1 TO WS-GET-HEALTH-COUNT
           
           PERFORM 4100-CALCULATE-HEALTH-METRICS
           PERFORM 4200-RETURN-HEALTH-STATUS
           .
       
       4100-CALCULATE-HEALTH-METRICS.
      *    CALCULATE HEALTH METRICS
           
           MOVE 'HEALTHY' TO WS-HEALTH-STATUS
           
      *    CALCULATE TOTAL REQUESTS
           COMPUTE WS-TOTAL-REQUESTS =
               WS-SUBMIT-CLAIM-COUNT +
               WS-GET-STATUS-COUNT +
               WS-GET-HEALTH-COUNT +
               WS-GET-POLICY-COUNT
           
      *    CALCULATE SUCCESS RATE
           COMPUTE WS-SUCCESSFUL-REQUESTS =
               WS-TOTAL-REQUESTS - WS-ERROR-COUNT
           
           MOVE WS-ERROR-COUNT TO WS-FAILED-REQUESTS
           
      *    CALCULATE AVERAGE RESPONSE TIME (MOCK)
           MOVE 150 TO WS-AVG-RESPONSE-TIME
      *    TODO: IMPLEMENT REAL RESPONSE TIME TRACKING - MIKE 2020
           
      *    CHECK IF DEGRADED
           IF WS-ERROR-COUNT > 100
               MOVE 'DEGRADED' TO WS-HEALTH-STATUS
           END-IF
           
      *    CHECK IF DOWN
           IF WS-ERROR-COUNT > 1000
               MOVE 'DOWN' TO WS-HEALTH-STATUS
           END-IF
           .
       
       4200-RETURN-HEALTH-STATUS.
      *    RETURN HEALTH STATUS
           
           IF WS-HEALTH-STATUS = 'HEALTHY'
               MOVE 200 TO WS-RESPONSE-CODE
           ELSE
               IF WS-HEALTH-STATUS = 'DEGRADED'
                   MOVE 200 TO WS-RESPONSE-CODE
               ELSE
                   MOVE 503 TO WS-RESPONSE-CODE
               END-IF
           END-IF
           
           MOVE 'API HEALTH CHECK COMPLETE' TO WS-RESPONSE-MESSAGE
           
      *    BUILD HEALTH RESPONSE
           STRING 'STATUS:'
                  WS-HEALTH-STATUS
                  ',TOTAL_REQUESTS:'
                  WS-TOTAL-REQUESTS
                  ',SUCCESS:'
                  WS-SUCCESSFUL-REQUESTS
                  ',FAILED:'
                  WS-FAILED-REQUESTS
                  ',AVG_RESPONSE_MS:'
                  WS-AVG-RESPONSE-TIME
               DELIMITED BY SIZE
               INTO LS-RESPONSE-PAYLOAD
           END-STRING
           .
       
       5000-HANDLE-GET-POLICY.
      *    HANDLE GET POLICY DETAILS REQUEST
      *    CALLED BY: POLICYMANAGEMENT, CUSTOMERPORTAL
           
           ADD 1 TO WS-GET-POLICY-COUNT
           
      *    EXTRACT POLICY NUMBER FROM REQUEST
      *    TODO: IMPLEMENT PROPER REQUEST PARSING - SARAH 2022
           
      *    LOOKUP POLICY
      *    TODO: IMPLEMENT ACTUAL POLICY LOOKUP - MIKE 2020
           
           IF CLMT-POL-NUM NOT = SPACES
               SET POLICY-FOUND TO TRUE
               PERFORM 5100-RETURN-POLICY-DETAILS
           ELSE
               PERFORM 5200-HANDLE-POLICY-NOT-FOUND
           END-IF
           .
       
       5100-RETURN-POLICY-DETAILS.
      *    RETURN POLICY DETAILS
           MOVE 200 TO WS-RESPONSE-CODE
           MOVE 'POLICY DETAILS RETRIEVED' TO WS-RESPONSE-MESSAGE
           
      *    BUILD POLICY RESPONSE
           STRING 'POLICY_NUMBER:'
                  CLMT-POL-NUM
                  ',STATUS:ACTIVE'
                  ',COVERAGE:STANDARD'
               DELIMITED BY SIZE
               INTO LS-RESPONSE-PAYLOAD
           END-STRING
           .
       
       5200-HANDLE-POLICY-NOT-FOUND.
      *    HANDLE POLICY NOT FOUND
           MOVE 404 TO WS-RESPONSE-CODE
           MOVE 'POLICY NOT FOUND' TO WS-RESPONSE-MESSAGE
           MOVE 'POLICY_NUMBER NOT FOUND' TO LS-RESPONSE-PAYLOAD
           
           ADD 1 TO WS-ERROR-COUNT
           .
       
       8000-HANDLE-UNKNOWN-ENDPOINT.
      *    HANDLE UNKNOWN ENDPOINT
           MOVE 404 TO WS-RESPONSE-CODE
           MOVE 'ENDPOINT NOT FOUND' TO WS-RESPONSE-MESSAGE
           STRING 'UNKNOWN ENDPOINT: '
                  WS-ENDPOINT
               DELIMITED BY SIZE
               INTO LS-RESPONSE-PAYLOAD
           END-STRING
           
           ADD 1 TO WS-ERROR-COUNT
           
           MOVE 'ERROR' TO WS-LOG-LEVEL
           MOVE 'UNKNOWN ENDPOINT REQUESTED' TO WS-LOG-MESSAGE
           PERFORM 9100-WRITE-LOG
           .
       
       9000-FINALIZE-RESPONSE.
      *    FINALIZE RESPONSE
           
      *    CALCULATE RESPONSE TIME
           ACCEPT WS-END-TIME FROM TIME
           PERFORM 9200-CALCULATE-RESPONSE-TIME
           
      *    COPY RESPONSE TO LINKAGE
           MOVE WS-RESPONSE-CODE TO LS-RESPONSE-CODE
           MOVE WS-RESPONSE-MESSAGE TO LS-RESPONSE-MESSAGE
           
      *    LOG RESPONSE
           MOVE 'INFO' TO WS-LOG-LEVEL
           STRING 'RESPONSE SENT: CODE='
                  WS-RESPONSE-CODE
                  ' TIME='
                  WS-RESPONSE-TIME-MS
                  'MS'
               DELIMITED BY SIZE
               INTO WS-LOG-MESSAGE
           END-STRING
           PERFORM 9100-WRITE-LOG
           .
       
       9100-WRITE-LOG.
      *    WRITE LOG ENTRY
      *    TODO: IMPLEMENT ACTUAL LOG WRITING TO FILE/DB - SARAH 2022
      *    FOR NOW JUST DISPLAY
           
           DISPLAY WS-LOG-TIMESTAMP ' '
                   WS-LOG-LEVEL ' '
                   WS-LOG-ENDPOINT ' '
                   WS-LOG-CONSUMER ' '
                   WS-LOG-MESSAGE
           .
       
       9200-CALCULATE-RESPONSE-TIME.
      *    CALCULATE RESPONSE TIME IN MILLISECONDS
      *    SIMPLIFIED CALCULATION
           
           COMPUTE WS-RESPONSE-TIME-MS =
               ((WS-END-HOUR - WS-START-HOUR) * 3600000) +
               ((WS-END-MINUTE - WS-START-MINUTE) * 60000) +
               ((WS-END-SECOND - WS-START-SECOND) * 1000)
           
           IF WS-RESPONSE-TIME-MS < 0
               MOVE 150 TO WS-RESPONSE-TIME-MS
           END-IF
           .

      *> Made with Bob
