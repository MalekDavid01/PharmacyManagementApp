## Prescribers Management
Description: Ensures the validity of prescribers by querying external professional license registries before processing prescriptions.
Classification: Support
Reason: This subdomain depends on an external service, since we query the license registry to validate the license. This helps support the core in proceeding with creating the prescriptions (we have to make sure the prescriber is legitimate before being able to proceed with handling the prescription)