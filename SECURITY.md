# Security boundaries

Never send internal source, confidential prompts, licensed books, private documents, credentials, identities, internal domains or deployment details to public GitHub or external models. Use synthetic fixtures here. Keep authorized private data in an approved local environment only. Deny inference egress and fail closed on local outage.

For the synthetic demo, keep inference on GPU-host loopback. Only the local Spring Boot proxy may call it after host smoke tests. Forward only the proxy via authenticated SSH with a loopback-only local bind. Require a separate developer credential at the proxy. Keep secrets outside Git and disable request, response and authorization logging. Do not expose public endpoints. Retire demo credentials and access paths before shared use.

Before any colleague access or authorized project testing, verify authentication, account isolation, transport protection, access revocation, usage controls and log redaction. Require authenticated access, least privilege, encrypted transport and private model endpoints. Disable body logging across proxies, traces and error paths. Keep aggregate metrics only by default. Restrict administration separately. Test denied access and revocation before pilot.

Report vulnerabilities privately to a maintainer via an approved channel or GitHub private reporting if enabled. Avoid sensitive public issues. For suspected exposure, restrict access, revoke affected secrets immediately and coordinate cleanup privately.
