# STS Fix

The previous ZIP had two dependency issues:
- auth-service JJWT dependencies had no versions.
- api-gateway used JJWT in JwtGatewayFilter but did not declare JJWT dependencies.

This v3 ZIP fixes both with JJWT 0.12.6.

In STS after importing: right-click each project -> Maven -> Update Project -> check Force Update -> Finish. Then Project -> Clean.
