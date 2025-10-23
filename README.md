# SENDGRID EMAIL INTEGRATION
This is a project to help a send email using a integration with your api and sendgrid mail service.

## Pather Strategy Interface
In this project the pattern strategy is apply in with two implementations:
 - MockEmailService
 - SmtpEmailService
When the app use in services with interface type. This can configure in application profile
using diferent profile, in test you user a MockEmailService for tests and in dev mode the 
app a Sendgrid mail service that need to be connect throw a personal account.

### Sendgrid Setps:
- [x] sendgrid.com
- [x] Create an accaunt (can be Start for free)
- [x] Do the cadastration
- [x] Do the Single Sender Verification
- [x] Create a Sender Verificarion
- [x] Integrate with Web api
- [x] Choose the tecnology
- [x] Create a key 
- [x] Set this key in local variable as
- [x] SENDGRID_API_KEY


