# Test Schedule
This document contains the Test schedule for the second sprint of the Planetarium project. It is organized by the Standard Testing Life Cycle phases, and includes entry and exit criteria for each phase.

## STLC Phases

### Phase 1: Test Analysis
In this phase, the testing team reviews and analyzes the requirements to understand what needs to be tested. They clarify any doubts with stakeholders and update their Requirement Traceability Matrix (RTM) to ensure all requirements will be covered by test cases. This is also when a shared GitHub repository is created and contributors are added

**Entry Criteria:**
- Test Documentation is available
- Stakeholder is available for clarification

**Exit Criteria:**
- Requirements are understood
- Requirement Traceability Matrix is updated with new resources
- Team GitHub repo is created and team members are added as contributors

### Phase 2: Test Planning
This phase involves planning the testing activities. Previously determined test basis are used to identify test conditions, and the RTM is updated to map any new requirements with pre-existing resources. The team updates their Jira Kanban Project: organizing issues into epics, stories, and subtasks, based on the test conditions they determined, and assigns story points to each issue to estimate the time effort required

**Entry Criteria:**
- RTM is available
- Test basis determined

**Exit Criteria:**
- Jira Kanban Project updated and team members are added
- New issues organized into epics, stories, and subtasks
- Story points assigned to issues

### Phase 3: Test Case Design
Test cases are designed based on the test conditions determined in the previous phase. The team determines the necessary test data for the integration and unit tests, and appropriate storage solutions are leveraged to facilitate the testing process

**Entry Criteria:**
- RTM updated as needed
- Issues organized

**Exit Criteria:**
- Test data determined
- Storage solutions for test data created

### Phase 4: Test Environment Setup
The test environment is prepared to ensure it mimics the production environment. The team sets up the test application and configures the environment to support the Planetarium application

**Entry Criteria:**
- Test data prepared
- Planetarium application available

**Exit Criteria:**
- Test suites created
- Environment configured for the Planetarium to function properly

### Phase 5: Test Execution
The final testing is performed in this phase. The team executes the test cases and generates test reports

**Entry Criteria:**
- Test application present
- Planetarium configured to run

**Exit Criteria:**
- Coverage is complete: every method listed in the API, Service, and Repository testing requirements has at least one positive test, plus negative tests for every associated requirement
- Every designed test case was executed and recorded as Pass / Fail
- Every Fail has an associated defect report referencing the affected SRS requirement; failures are triaged, not merely counted
- Reports are saved in HTML and XML

### Phase 6: Test Cycle Closure
This final phase involves wrapping up the testing activities. The team reviews the test results and creates defect reports for any issues found, linking them to the appropriate issues

**Entry Criteria:**
- Test results available

**Exit Criteria:**
- Requirements coverage is complete — every SRS requirement (Security, User, Planet, and Moon) has an executed test case and no gaps remain
- All discovered defects are triaged: each has a severity + priority
- Defect reports are created and linked to the appropriate issues
- Test results are saved in a centralized location
- Sprint Retrospective is written and dated before Cycle Closure

### Post Test Lifecycle
Once the Testing Lifecycle has been completed, work on the stretch goal requirements in the [SRS](Software%20Requirement%20Specifications.md) may begin: fixing reported defects, database migration, DevOps, and the development pathways
