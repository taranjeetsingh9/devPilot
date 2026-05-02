      ******************************************************************
      * POLICY MASTER COPYBOOK - POLCPY.CPY
      * CREATED BY: MIKE JOHNSON - 2012
      * UPDATED: VARIOUS DEVELOPERS 2012-2023
      * 
      * NOTE: THIS USES DIFFERENT NAMING THAN CLMCPY BECAUSE
      *       MIKE LIKED FULL WORDS INSTEAD OF ABBREVIATIONS
      *       - SARAH 2021
      *
      * USED BY: POLICY MANAGEMENT SYSTEM, CLAIM PROCESSING,
      *          BILLING, CUSTOMER PORTAL, AND PROBABLY MORE
      ******************************************************************
      
       01  POLICY-MASTER-RECORD.
      
      *    POLICY HEADER
           05  POLICY-HEADER.
               10  POLICY-NUMBER           PIC X(20).
      *            FORMAT: POL-YYYY-NNNNNNNN
               10  POLICY-STATUS           PIC X(10).
      *            ACTIVE, INACTIVE, SUSPENDED, CANCELLED, LAPSED
      *            EXPIRED, PENDING, TERMINATED (ADDED 2019)
               10  POLICY-TYPE             PIC X(15).
      *            INDIVIDUAL, FAMILY, GROUP, CORPORATE
               10  PRODUCT-CODE            PIC X(10).
      *            LINKS TO PRODUCT MASTER TABLE
               10  PRODUCT-NAME            PIC X(50).
      *           DENORMALIZED FOR PERFORMANCE (MIKE'S IDEA)
               10  POLICY-EFFECTIVE-DATE   PIC 9(08).
               10  POLICY-EXPIRY-DATE      PIC 9(08).
               10  POLICY-ISSUE-DATE       PIC 9(08).
               10  POLICY-CANCEL-DATE      PIC 9(08).
      *            ONLY POPULATED IF CANCELLED
               10  POLICY-RENEW-DATE       PIC 9(08).
      
      *    POLICYHOLDER INFO
           05  POLICYHOLDER.
               10  HOLDER-ID               PIC X(15).
               10  HOLDER-FIRST-NAME       PIC X(30).
               10  HOLDER-LAST-NAME        PIC X(40).
               10  HOLDER-MIDDLE-INITIAL   PIC X(01).
               10  HOLDER-DATE-OF-BIRTH    PIC 9(08).
               10  HOLDER-SSN              PIC 9(09).
      *            TODO: MASK THIS IN LOGS - NS-3344
               10  HOLDER-GENDER           PIC X(01).
      *            M=MALE F=FEMALE O=OTHER U=UNKNOWN
               10  HOLDER-MARITAL-STATUS   PIC X(01).
      *            S=SINGLE M=MARRIED D=DIVORCED W=WIDOWED
               10  HOLDER-PHONE-PRIMARY    PIC X(15).
               10  HOLDER-PHONE-SECONDARY  PIC X(15).
               10  HOLDER-EMAIL            PIC X(60).
      
      *    MAILING ADDRESS
           05  MAILING-ADDRESS.
               10  MAIL-ADDRESS-LINE-1     PIC X(50).
               10  MAIL-ADDRESS-LINE-2     PIC X(50).
               10  MAIL-CITY               PIC X(30).
               10  MAIL-STATE              PIC X(02).
               10  MAIL-ZIP-CODE           PIC X(10).
               10  MAIL-COUNTRY            PIC X(03).
      *            ALWAYS USA BUT FIELD EXISTS FOR FUTURE
      
      *    BILLING ADDRESS (SOMETIMES DIFFERENT FROM MAILING)
           05  BILLING-ADDRESS.
               10  BILL-ADDRESS-LINE-1     PIC X(50).
               10  BILL-ADDRESS-LINE-2     PIC X(50).
               10  BILL-CITY               PIC X(30).
               10  BILL-STATE              PIC X(02).
               10  BILL-ZIP-CODE           PIC X(10).
               10  BILL-COUNTRY            PIC X(03).
      
      *    COVERAGE DETAILS
           05  COVERAGE-INFO.
               10  COVERAGE-LEVEL          PIC X(10).
      *            BASIC, STANDARD, PREMIUM, PLATINUM
               10  COVERAGE-START-DATE     PIC 9(08).
               10  COVERAGE-END-DATE       PIC 9(08).
               10  ANNUAL-DEDUCTIBLE       PIC 9(07)V99.
               10  DEDUCTIBLE-MET-YTD      PIC 9(07)V99.
      *            YEAR TO DATE DEDUCTIBLE MET
               10  OUT-OF-POCKET-MAX       PIC 9(07)V99.
               10  OUT-OF-POCKET-MET-YTD   PIC 9(07)V99.
               10  COINSURANCE-PERCENT     PIC 9(03)V99.
      *            PERCENTAGE LIKE 80.00 FOR 80%
               10  COPAY-PRIMARY-CARE      PIC 9(05)V99.
               10  COPAY-SPECIALIST        PIC 9(05)V99.
               10  COPAY-EMERGENCY         PIC 9(05)V99.
               10  COPAY-URGENT-CARE       PIC 9(05)V99.
      
      *    PREMIUM INFORMATION
           05  PREMIUM-INFO.
               10  PREMIUM-AMOUNT          PIC 9(07)V99.
      *            MONTHLY PREMIUM
               10  PREMIUM-FREQUENCY       PIC X(10).
      *            MONTHLY, QUARTERLY, SEMI-ANNUAL, ANNUAL
               10  PREMIUM-DUE-DATE        PIC 9(08).
               10  PREMIUM-PAID-DATE       PIC 9(08).
               10  PREMIUM-PAID-AMOUNT     PIC 9(07)V99.
               10  PREMIUM-PAST-DUE-FLAG   PIC X(01).
      *            Y=YES N=NO
               10  PREMIUM-GRACE-PERIOD    PIC 9(03).
      *            DAYS
               10  LAST-PAYMENT-DATE       PIC 9(08).
               10  LAST-PAYMENT-AMOUNT     PIC 9(07)V99.
               10  LAST-PAYMENT-METHOD     PIC X(10).
      *            CHECK, ACH, CREDIT, DEBIT, CASH, WIRE
      
      *    COVERED MEMBERS (UP TO 8)
           05  COVERED-MEMBERS.
               10  MEMBER OCCURS 8 TIMES.
                   15  MEMBER-ID           PIC X(15).
                   15  MEMBER-FIRST-NAME   PIC X(30).
                   15  MEMBER-LAST-NAME    PIC X(40).
                   15  MEMBER-DOB          PIC 9(08).
                   15  MEMBER-SSN          PIC 9(09).
                   15  MEMBER-RELATIONSHIP PIC X(10).
      *                SELF, SPOUSE, CHILD, DEPENDENT, OTHER
                   15  MEMBER-GENDER       PIC X(01).
                   15  MEMBER-STATUS       PIC X(10).
      *                ACTIVE, INACTIVE, REMOVED
                   15  MEMBER-EFF-DATE     PIC 9(08).
                   15  MEMBER-TERM-DATE    PIC 9(08).
      
      *    BENEFICIARY INFO (UP TO 3)
           05  BENEFICIARIES.
               10  BENEFICIARY OCCURS 3 TIMES.
                   15  BENEF-NAME          PIC X(60).
                   15  BENEF-RELATIONSHIP  PIC X(20).
                   15  BENEF-PERCENT       PIC 9(03)V99.
      *                PERCENTAGE OF BENEFIT
                   15  BENEF-SSN           PIC 9(09).
                   15  BENEF-DOB           PIC 9(08).
                   15  BENEF-ADDRESS       PIC X(100).
                   15  BENEF-PHONE         PIC X(15).
      
      *    AGENT/BROKER INFORMATION
           05  AGENT-INFO.
               10  AGENT-ID                PIC X(10).
               10  AGENT-NAME              PIC X(50).
               10  AGENT-PHONE             PIC X(15).
               10  AGENT-EMAIL             PIC X(60).
               10  AGENT-COMMISSION-PCT    PIC 9(03)V99.
               10  BROKER-ID               PIC X(10).
               10  BROKER-NAME             PIC X(50).
      
      *    UNDERWRITING INFO
           05  UNDERWRITING.
               10  UNDERWRITING-STATUS     PIC X(15).
      *            APPROVED, DECLINED, PENDING, CONDITIONAL
               10  UNDERWRITING-DATE       PIC 9(08).
               10  UNDERWRITER-ID          PIC X(10).
               10  UNDERWRITER-NAME        PIC X(50).
               10  RISK-CLASS              PIC X(10).
      *            PREFERRED, STANDARD, SUBSTANDARD, DECLINED
               10  HEALTH-QUESTIONS-FLAG   PIC X(01).
      *            Y=COMPLETED N=NOT COMPLETED
               10  MEDICAL-EXAM-FLAG       PIC X(01).
               10  MEDICAL-EXAM-DATE       PIC 9(08).
      
      *    CLAIMS SUMMARY (DENORMALIZED FOR REPORTING)
           05  CLAIMS-SUMMARY.
               10  TOTAL-CLAIMS-COUNT      PIC 9(07).
               10  TOTAL-CLAIMS-AMOUNT     PIC 9(11)V99.
               10  TOTAL-PAID-AMOUNT       PIC 9(11)V99.
               10  LAST-CLAIM-DATE         PIC 9(08).
               10  LAST-CLAIM-NUMBER       PIC X(12).
               10  OPEN-CLAIMS-COUNT       PIC 9(05).
               10  DENIED-CLAIMS-COUNT     PIC 9(05).
      
      *    SYSTEM FIELDS
           05  SYSTEM-FIELDS.
               10  RECORD-CREATE-DATE      PIC 9(08).
               10  RECORD-CREATE-TIME      PIC 9(06).
               10  RECORD-CREATE-USER      PIC X(20).
               10  RECORD-UPDATE-DATE      PIC 9(08).
               10  RECORD-UPDATE-TIME      PIC 9(06).
               10  RECORD-UPDATE-USER      PIC X(20).
               10  RECORD-VERSION          PIC 9(05).
               10  RECORD-SOURCE           PIC X(10).
      *            WEB, AGENT, BATCH, API, MIGRATION, MANUAL
               10  RECORD-LOCK-FLAG        PIC X(01).
               10  RECORD-DELETE-FLAG      PIC X(01).
      
      *    COMPLIANCE FLAGS
           05  COMPLIANCE-FLAGS.
               10  HIPAA-CONSENT-FLAG      PIC X(01).
               10  HIPAA-CONSENT-DATE      PIC 9(08).
               10  PRIVACY-NOTICE-FLAG     PIC X(01).
               10  PRIVACY-NOTICE-DATE     PIC 9(08).
               10  MARKETING-OPT-IN        PIC X(01).
               10  PAPERLESS-OPT-IN        PIC X(01).
               10  AUTO-RENEW-FLAG         PIC X(01).
      
      *    LEGACY FIELDS (DO NOT USE - KEPT FOR COMPATIBILITY)
           05  LEGACY-FIELDS.
               10  OLD-POLICY-NUMBER       PIC X(15).
      *            FROM PREVIOUS SYSTEM MIGRATION 2012
               10  LEGACY-SYSTEM-ID        PIC X(20).
      *            LEGASYS POLICY ID - SYSTEM DECOMM 2019
               10  CONVERSION-DATE         PIC 9(08).
               10  CONVERSION-FLAG         PIC X(01).
               10  FILLER                  PIC X(50).
      *            RESERVED - MIKE 2012

# Made with Bob
