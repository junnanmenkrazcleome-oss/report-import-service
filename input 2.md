Hey team,

A customer's security team is going to audit `report-import-service` on **December 18, 2026**. Their scanner just ran against our dependency list and flagged a bunch of findings.

Before the audit date, we need this sorted out cleanly:

1. **Triage every vulnerable dependency (including transitive ones)** and clearly state whether our code is actually exposed in how we call or use it.
2. **Fix everything exploitable before the audit.**
3. **Document any remaining exceptions properly:** nothing may be marked as accepted risk without a written reason explaining why.
4. **Keep compatibility intact:** public behaviour and method signatures must stay the same, and all existing tests must stay green.
5. **Automate going forward:** CI must block known vulnerabilities from now on, and dependencies must be kept up to date automatically.
6. **Customer deliverable:** produce a PDF report for the customer covering the audit findings, remediations, and status.

Please take ownership of getting this ready ahead of December 18.
