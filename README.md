# Subnetting with TDD

In this exercise, you will build a small Spring Boot API that accepts an IPv4 address in CIDR notation (e.g., 10.43.134.10/11) and returns detailed subnet information.

The goal is not only to learn subnetting logic, but to practice Test-Driven Development (TDD) by growing the solution one tiny step at a time.

**`GET /api/subnet?cidr=10.43.134.10/11`**
```json
{
  "cidr": "10.43.134.10/11",
  "subnetMask": "255.224.0.0",
  "networkAddress": "10.32.0.0",
  "firstHostAddress": "10.32.0.1",
  "lastHostAddress": "10.63.255.254",
  "broadcastAddress": "10.63.255.255",
  "nextSubnet": "10.64.0.0",
  "totalHosts": 2097152,
  "usableHosts": 2097150
}
```

## Hints

In Java, we can use 