# Lambda deployment instructions

## 1. Build the project
mvn clean package

## 2. Deploy with AWS SAM (recommended)
- Install AWS SAM CLI: https://docs.aws.amazon.com/serverless-application-model/latest/developerguide/install-sam-cli.html
- Deploy:
  sam deploy --guided

## 3. Manual deployment (zip)
- After building, upload `target/mailproc-1.0-SNAPSHOT-shaded.jar` as your Lambda deployment package.
- Set the handler to: `com.example.EmailLambdaHandler::handleRequest`
- Set runtime to: `java17`
- Configure environment variables for SMTP credentials in the Lambda console or via CloudFormation.

## 4. Environment Variables
- SMTP_HOST
- SMTP_PORT
- SMTP_USER
- SMTP_PASS
- SMTP_FROM

## 5. IAM Permissions
- Lambda needs at least the AWSLambdaBasicExecutionRole policy.
