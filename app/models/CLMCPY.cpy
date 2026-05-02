      ******************************************************************
      * CLAIM DATA COPYBOOK - CLMCPY.CPY
      * ORIGINAL AUTHOR: DAVE MITCHELL - 2009
      * LAST MODIFIED: SARAH CHEN - 2021 (SEE NS-4521)
      * 
      * WARNING: DO NOT MODIFY WITHOUT CHECKING LEGASYS INTERFACE
      * NOTE: LEGASYS WAS DECOMM IN 2019 BUT KEEPING THIS COMMENT
      *       JUST IN CASE - MIKE 2020
      *
      * THIS COPYBOOK IS USED BY:
      * - CLMPRC01 (CLAIM PROCESSING)
      * - CLMVAL02 (CLAIM VALIDATION) 
      * - CLMAPI (API INTERFACE)
      * - PROBABLY OTHERS IDK - DAVE
      ******************************************************************
      
       01  CLAIM-MASTER-RECORD.
      *    CLAIM HEADER INFO
           05  CLM-HDR.
               10  CLM-ID                  PIC X(12).
               10  CLM-NUM                 PIC 9(10).
      *        TODO: CONSOLIDATE CLM-ID AND CLM-NUM - NS-2891
               10  CLM-STS                 PIC X(02).
      *            01=NEW 02=PEND 03=APPR 04=DENY 05=PAID
      *            06=CANC 07=SUSP 08=REIN 09=CLOS
      *            10=FRAUD (ADDED 2018 - MIKE)
               10  CLM-TP                  PIC X(03).
      *            MED=MEDICAL HOS=HOSPITAL DEN=DENTAL
      *            VIS=VISION LIF=LIFE DIS=DISABILITY
      *            ACC=ACCIDENT (LEGACY - NO LONGER USED)
               10  CLM-SUBTP               PIC X(04).
      *            SUBTYPE CODES - SEE WIKI (WHICH WIKI? - SARAH)
               10  CLM-PRI                 PIC 9(01).
      *            1=LOW 2=MED 3=HIGH 4=URGENT 5=CRITICAL
               10  CLMT-DT                 PIC 9(08).
      *            YYYYMMDD FORMAT
               10  CLM-RCV-DT              PIC 9(08).
               10  CLM-PROC-DT             PIC 9(08).
               10  CLM-PAID-DT             PIC 9(08).
      *            PAID DATE SOMETIMES NULL - HANDLE IN CODE
               10  CLM-CLOSE-DT            PIC 9(08).
      
      *    CLAIMANT INFORMATION
           05  CLMT-INFO.
               10  CLMT-ID                 PIC X(15).
               10  CLMT-POL-NUM            PIC X(20).
      *            POLICY NUMBER - LINKS TO POLCPY
               10  CLMT-FNAME              PIC X(30).
               10  CLMT-LNAME              PIC X(40).
               10  CLMT-MI                 PIC X(01).
               10  CLMT-DOB                PIC 9(08).
               10  CLMT-SSN                PIC 9(09).
      *            TODO: ENCRYPT SSN FIELD - NS-1204 (DAVE 2015)
      *            TODO: STILL NOT ENCRYPTED - SARAH 2021
               10  CLMT-PHONE              PIC X(15).
               10  CLMT-EMAIL              PIC X(60).
      *            EMAIL ADDED 2017 - NOT VALIDATED ANYWHERE
      
      *    ADDRESS INFO (LEGACY STRUCTURE - DO NOT CHANGE)
           05  CLMT-ADDR.
               10  ADDR-LINE1              PIC X(50).
               10  ADDR-LINE2              PIC X(50).
               10  ADDR-CITY               PIC X(30).
               10  ADDR-ST                 PIC X(02).
      *            STATE CODE
               10  ADDR-ZIP                PIC X(10).
      *            ZIP+4 FORMAT: 12345-6789
               10  ADDR-CTRY               PIC X(03).
      *            COUNTRY CODE - ALWAYS USA FOR NOW
      
      *    FINANCIAL INFORMATION
           05  CLM-FIN.
               10  CLM-AMT                 PIC 9(09)V99.
      *            CLAIMED AMOUNT
               10  CLM-APPR-AMT            PIC 9(09)V99.
      *            APPROVED AMOUNT (MAY BE LESS THAN CLAIMED)
               10  CLM-PAID-AMT            PIC 9(09)V99.
      *            ACTUALLY PAID (SHOULD MATCH APPR BUT SOMETIMES DOESNT)
               10  CLM-DED                 PIC 9(07)V99.
      *            DEDUCTIBLE APPLIED
               10  CLM-COINS               PIC 9(03)V99.
      *            COINSURANCE PERCENTAGE
               10  CLM-COPAY               PIC 9(05)V99.
      *            COPAY AMOUNT
               10  CLM-OOP                 PIC 9(07)V99.
      *            OUT OF POCKET
               10  CLM-TAX                 PIC 9(07)V99.
      *            TAX AMOUNT (ONLY FOR CERTAIN STATES)
               10  CLM-CURR                PIC X(03).
      *            CURRENCY CODE - ALWAYS USD BUT FIELD EXISTS
      
      *    PROVIDER INFORMATION
           05  PROV-INFO.
               10  PROV-ID                 PIC X(15).
               10  PROV-NPI                PIC 9(10).
      *            NATIONAL PROVIDER IDENTIFIER
               10  PROV-NAME               PIC X(60).
               10  PROV-TAX-ID             PIC X(12).
               10  PROV-SPEC               PIC X(04).
      *            SPECIALTY CODE - SEE PROVIDER MASTER
               10  PROV-PHONE              PIC X(15).
               10  PROV-FAX                PIC X(15).
      *            FAX? REALLY? YES REALLY - DAVE
      
      *    DIAGNOSIS CODES (UP TO 5)
           05  DIAG-CODES.
               10  DIAG-CD OCCURS 5 TIMES.
                   15  DIAG-CODE           PIC X(08).
      *                ICD-10 CODES
                   15  DIAG-DESC           PIC X(100).
                   15  DIAG-SEQ            PIC 9(01).
      *                SEQUENCE NUMBER
      
      *    PROCEDURE CODES (UP TO 10)
           05  PROC-CODES.
               10  PROC-CD OCCURS 10 TIMES.
                   15  PROC-CODE           PIC X(10).
      *                CPT/HCPCS CODES
                   15  PROC-DESC           PIC X(100).
                   15  PROC-DT             PIC 9(08).
                   15  PROC-AMT            PIC 9(07)V99.
                   15  PROC-UNITS          PIC 9(03).
      
      *    ADJUDICATION INFO
           05  ADJ-INFO.
               10  ADJ-CD                  PIC X(04).
      *            ADJUDICATION CODE
               10  ADJ-RSN                 PIC X(200).
      *            REASON FOR DECISION
               10  ADJ-BY                  PIC X(30).
      *            ADJUDICATOR NAME
               10  ADJ-DT                  PIC 9(08).
               10  ADJ-NOTES               PIC X(500).
      *            FREEFORM NOTES - SOMETIMES CONTAINS SENSITIVE INFO
      
      *    SYSTEM FIELDS
           05  SYS-INFO.
               10  REC-CREAT-DT            PIC 9(08).
               10  REC-CREAT-TM            PIC 9(06).
      *            HHMMSS FORMAT
               10  REC-CREAT-USER          PIC X(20).
               10  REC-UPD-DT              PIC 9(08).
               10  REC-UPD-TM              PIC 9(06).
               10  REC-UPD-USER            PIC X(20).
               10  REC-VER                 PIC 9(05).
      *            VERSION NUMBER - INCREMENTS ON EACH UPDATE
               10  REC-SRC                 PIC X(10).
      *            SOURCE SYSTEM: WEB, BATCH, API, LEGASYS, MANUAL
               10  REC-LOCK-FLG            PIC X(01).
      *            Y=LOCKED N=UNLOCKED
               10  REC-DEL-FLG             PIC X(01).
      *            Y=DELETED N=ACTIVE (SOFT DELETE)
      
      *    AUDIT TRAIL (LAST 3 CHANGES ONLY)
           05  AUDIT-TRAIL.
               10  AUDIT-ENTRY OCCURS 3 TIMES.
                   15  AUDIT-DT            PIC 9(08).
                   15  AUDIT-TM            PIC 9(06).
                   15  AUDIT-USER          PIC X(20).
                   15  AUDIT-ACTION        PIC X(10).
      *                CREATE, UPDATE, DELETE, APPROVE, DENY, etc
                   15  AUDIT-FIELD         PIC X(30).
      *                WHICH FIELD CHANGED
                   15  AUDIT-OLD-VAL       PIC X(50).
                   15  AUDIT-NEW-VAL       PIC X(50).
      
      *    INTEGRATION FLAGS (ADDED OVER TIME BY DIFFERENT PEOPLE)
           05  INTEG-FLAGS.
               10  SENT-TO-BILLING         PIC X(01).
      *            Y/N FLAG
               10  SENT-TO-FRAUD           PIC X(01).
               10  SENT-TO-POLICY          PIC X(01).
               10  SENT-TO-CUSTOMER        PIC X(01).
               10  SENT-TO-REPORTING       PIC X(01).
               10  SENT-TO-COMPLIANCE      PIC X(01).
               10  SENT-TO-LEGASYS         PIC X(01).
      *            LEGACY SYSTEM - NO LONGER EXISTS BUT FLAG REMAINS
               10  FILLER                  PIC X(10).
      *            RESERVED FOR FUTURE USE (DAVE 2009)

# Made with Bob
