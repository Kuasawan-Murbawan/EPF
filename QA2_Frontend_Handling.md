/*

  Question A2 (Frontend React / JavaScript — Preventing Duplicate Withdrawals & Handling API Errors)

  Prompt: On the i-Akaun Akaun Fleksibel withdrawal form, users occasionally double-click 'Submit Withdrawal' on slow mobile networks, 
  causing duplicate API requests, or lose their draft state on a transient 503 error. 
  
  Describe (with React/JS code or structured pseudocode) how you would fix this across BOTH the frontend and backend.
  
  Model Solution (Frontend): (1) Disable the submit button immediately using an `isSubmitting` state/ref lock (`useRef` prevents race conditions within the same render tick) and display a loading spinner. (2) Generate a UUID `Idempotency-Key` header per withdrawal attempt (kept in state until success or user edits amount) so retries send the exact same key. (3) Perform client-side validation (min RM50, amount <= available balance) before calling the API. (4) Differentiate HTTP errors in Axios interceptor/catch block: 401 -> redirect/refresh session; 400/409 -> display clear field/business message without wiping form; 503/network timeout -> preserve inputs and offer safe retry.
  Model Solution (Backend): Never rely on UI button disabling alone. Store `(idempotency_key, member_id)` with a UNIQUE constraint in SQL Server; if a duplicate request arrives with the same key, return the original result rather than debiting twice. Wrap the balance check + debit inside a database transaction with row-level locking (`UPDLOCK`/`HOLDLOCK` or optimistic locking via `@Version`).


*/

FrontEnd

- after user clicked submit, disable the submit button
- update the page isSubmitting to become gray and not interactive (except cancel button) to avoid user from submitting again
- use put because put is idempotent (submitting many times will not affect differently)
- create idempotency key for each request and attach it to the request to BE
  - attach the same key if the user resubmit the form
  - if user change the value, create a different key
- after response has been received, check if the idempotency key is the same with the created one

Backend
- receive the request with the idempotency key
- store the idempotency key to "received" transaction useing UNIQUE constraint in SQL
  - status FAILED, IN_PROGRESS, COMPLETED
- for each new transactions, check if the same idempotency key has been logged
  - if it has, check whehter the request has been fully processed or have an error
  - that way we can know if its a retry or not
- after request has been processed, response by sending the same idempotency key





