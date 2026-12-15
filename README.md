# Wing

Wing is an independent personal project that reconstructs **Badlion Client 4.5.12** into a maintainable, independently buildable source project.

The original application is the reference implementation. The first milestone is a source reconstruction that reproduces the original application's functionality and observable behavior. Substantial Wing-specific changes come only after that milestone.

## Current status

**Stage: reconnaissance.** The original installer has been retrieved, verified, and inventoried; architecture recovery is in progress. There is no buildable reconstruction yet. Build instructions will be added here once the build system is reconstructed and verified.

## Objectives

1. Reconstruct the original Badlion Client 4.5.12 application from the published installer.
2. Understand its architecture, dependencies, and update infrastructure.
3. Produce a source project that builds independently and reproduces the original behavior.
4. Only after the reconstruction milestone: implement Wing-specific changes.

## Reference artifact

The original installer is preserved as a GitHub release asset and is not stored in the source tree:

- Release: [`V4.5.12`](https://github.com/ZaminMC/WingClient/releases/tag/V4.5.12)
- Asset: `Badlion.Client.Setup.4.5.12.exe` (155,026,640 bytes)
- SHA-256: `2ad2ab5c346b84bcb66ac319a2b40644c4288e528e89948079708239d65440ce`
- PE version metadata: `ProductName = Badlion Client`, `FileVersion = 4.5.12`

See [`reconnaissance/INVENTORY.md`](reconnaissance/INVENTORY.md) for the component inventory.

## Repository layout

```
reconnaissance/   Installer and architecture findings
recovered/        Recovered source and resources (provenance documented)
reconstructed/    Reconstructed buildable source
verification/     Test plans and original-vs-reconstructed comparison
documentation/    Progress, limitations, engineering decisions
```

## Issues

The GitHub issue tracker is the project's task list: [Issues](https://github.com/ZaminMC/WingClient/issues). Use it to report bugs, reconstruction findings, and build problems.
