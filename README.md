# jenny-mod-minecraft

Loader compatibility inspector and **GeckoLib** dependency validator for **Jenny Mod** across **Minecraft Forge / Fabric** and Bedrock addon packs.

<p align="center">
<img width="447" height="447" alt="images1" src="https://github.com/user-attachments/assets/fd07346b-9ab6-47b6-a1b0-44a315222136" />

<img width="789" height="389" alt="images2" src="https://github.com/user-attachments/assets/1e854e6c-af2d-42ce-bdf4-291ba0e27940" />

## Mod Loader & Dependency Verification

- Checks installed Forge/Fabric loader API versions and verifies required `geckolib` animation library jars.
- Validates resource-pack and behavior-pack UUID bindings before loading existing worlds.
<img width="1280" height="720" alt="images3" src="https://github.com/user-attachments/assets/0b0942ff-0c19-4680-9fee-90db7263c534" />

```bash
javac src/ModEnvAudit.java
java -cp src ModEnvAudit 1.12.2 forge
```
<img width="686" height="386" alt="images4" src="https://github.com/user-attachments/assets/da5ae4b6-efa4-4adf-9e1d-cfeb62cf88a2" />

<p align="center">
<img width="395" height="632" alt="images5" src="https://github.com/user-attachments/assets/e680eb7e-5d79-4327-b5c3-e7d735285930" />
<img width="596" height="335" alt="images6" src="https://github.com/user-attachments/assets/524e6f05-4a39-4f08-ae5a-7c3ba061c41f" />
  <img width="526" height="257" alt="images7" src="https://github.com/user-attachments/assets/bfede5a9-c6b6-4306-ada1-ba11fee208f5" />
