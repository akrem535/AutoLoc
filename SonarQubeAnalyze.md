# Impact Faible

- This block of commented-out lines of code should be removed. [java:S125]
- Rename this generic name to match the regular expression `^[A-Z][0-9]?$`. [java:S119]

# Impact Moyen

- Replace this use of System.out by a logger. [java:S106]

# Impact Important
- Add a nested comment explaining why this method is empty, throw an UnsupportedOperationException or complete the implementation. [java:S1186]
- Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method. [java:S8688]