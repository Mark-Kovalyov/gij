#!/bin/bash -v

git secrets --scan

gitleaks detect .

uvx --from trufflehog trufflehog .
