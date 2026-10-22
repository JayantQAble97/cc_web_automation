# Configuration

Product test directories and client/environment base URLs are configured in [`cc.config.yaml`](../cc.config.yaml).
The active product is read from `PROJECT`, and `CLIENT` selects a client under that product.
An unknown environment falls back to that client's `QA` URL.

TripStacc currently supports the `BOB` and `IDFC` clients. Add or update their environment URLs in `cc.config.yaml`.
