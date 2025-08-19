# 🎵 Plataforma de Áudio (Java)

Este é um projeto simples em **Java** para treinar **orientação a objetos**, utilizando **herança, interfaces e polimorfismo**.

---

## 📌 Estrutura

- `Audio` → classe base para qualquer tipo de áudio (possui título, curtidas, reproduções).
- `Musica` → herda de `Audio`, representa uma música.
- `Podcast` → herda de `Audio`, representa um podcast.
- `Classifica` → interface que define como cada tipo de áudio deve ser classificado.
    - Música → classificação = curtidas + reproduções.
    - Podcast → classificação = curtidas × quantidade de episódios.
- `App` → classe de teste para instanciar objetos e rodar o sistema.

---

## 🚀 Como rodar

1. Clone este repositório ou copie os arquivos para seu projeto Java.
2. Compile o código:

   ```bash
   javac App.java com/musicaplataforma/**/*.java
