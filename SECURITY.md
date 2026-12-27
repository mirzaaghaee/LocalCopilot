# Security boundaries

Never send internal source, confidential prompts, licensed books, private documents, credentials, identities, internal domains or deployment details to public GitHub or external models. Use synthetic fixtures here. Keep authorized private data in an approved local environment only. Deny inference egress and fail closed on local outage.

For the synthetic demo, bind the model API to loopback and use an authenticated SSH tunnel with a loopback-only local forward. An alternative private network must enforce workstation restrictions, encryption and authentication. Never expose a public endpoint. Disable developer bypasses before shared use.

Before any colleague access or authorized project testing, verify authentication, account isolation, transport protection, access revocation, usage controls and log redaction. Require authenticated access, least privilege, encrypted transport and private model endpoints. Disable body logging across proxies, traces and error paths. Keep aggregate metrics only by default. Restrict administration separately. Test denied access and revocation before pilot.

Report vulnerabilities privately to a maintainer via an approved channel or GitHub private reporting if enabled. Avoid sensitive public issues. For suspected exposure, restrict access, revoke affected secrets immediately and coordinate cleanup privately.
