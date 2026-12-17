# Wing

Wing is an independent personal project that reconstructs **Badlion Client 4.5.12** into a maintainable, independently buildable source project.

The original application is the reference implementation. The first milestone is a source reconstruction that reproduces the original application's functionality and observable behavior. Substantial Wing-specific changes come only after that milestone.

## Status

**Stage: reconstruction.** The launcher shell builds and boots the reconstructed renderer: the app window (`app.html`) and the chat window (`chat.html`) run the bundles built from `reconstructed/renderer/`, the chat window stays hidden until the recovered `show-chat-window` channel shows it, and the preload exposes the recovered `launcherApp` and `streams` surfaces. Backend flows that depend on the not-yet-reconstructed parts (Microsoft OAuth token exchange, native launch paths, gRPC stream transport) reject with explicit errors instead of faking behavior.

Live, generated from an evidence-backed component inventory:

- [Current progress dashboard](https://zaminmc.github.io/WingClient/progress.html) — reconstruction-progress cards, per-component recovery/implementation/verification states with evidence links, executed test results per package, outstanding and blocked work.
- [Progress history](https://zaminmc.github.io/WingClient/history.html) — dated snapshots keyed to commits, trends and daily changes.

What the numbers mean: "Reconstruction progress" is the share of engineering components whose implementation is reconstructed **and** whose verification is an executed check (executed test suites or an executed CI gate). It never uses LOC, file counts, commit counts or generated-code volume as proxies; every tracked repository file is claimed by exactly one inventory component, and the generator fails when that coverage breaks. Detailed measurement definitions are on the dashboard.

Reconstruction-progress work tracks the original 4.5.12 behavior. Wing-specific development comes only after the reconstruction milestone and will be reported separately by the same components.

The dashboards are static GitHub Pages pages backed by `docs/progress.json` / `docs/history.json`, generated deterministically by `tools/progress.py` from `tools/component_inventory.json`, `tools/verification.json` and the `tools/history.json` snapshot ledger, and deployed automatically on pushes to `integration`.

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
