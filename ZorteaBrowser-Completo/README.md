# Zortéa Browser — projeto Android TV

Projeto Android recriado com estrutura Gradle correta e compilação automática pelo GitHub Actions.

## O que está incluído
- Aplicativo Android em Java, em modo paisagem.
- Interface escura com botões grandes e foco para controle remoto.
- Navegação WebView, barra de endereço e pesquisa.
- Atalhos para YouTube, Netflix, Premiere e Pluto TV.
- Botão de transmissão que tenta abrir as configurações Wi‑Fi Display/Miracast do aparelho.
- Configuração de compilação automática no GitHub Actions.

## Gerar o APK sem instalar Android Studio
1. Extraia o ZIP.
2. Envie o conteúdo da pasta `ZorteaBrowser-Completo` para a raiz do repositório GitHub, mantendo as pastas.
3. No GitHub, abra a aba **Actions**.
4. Aguarde o workflow **Build Android APK** terminar com um visto verde.
5. Abra a execução concluída, desça até **Artifacts** e baixe `ZorteaBrowser-apk`.
6. Extraia o arquivo baixado. O APK estará dentro dele como `app-debug.apk`.

O workflow usa Java 17 e Gradle 8.9 no GitHub Actions. Não é necessário criar `gradlew` manualmente para esse fluxo.

## Abrir e compilar no Windows
Requer JDK 17 e Gradle 8.9 instalado. Na pasta raiz do projeto, execute:
`gradle assembleDebug`
O APK será criado em `app/build/outputs/apk/debug/app-debug.apk`.

## Limitações importantes
- Este ZIP é um novo projeto organizado, não uma cópia byte a byte do repositório anterior.
- O APK ainda precisa ser compilado pelo GitHub Actions ou em um computador com o ambiente Android/Gradle adequado. Não foi possível executar a compilação neste ambiente.
- A presença de atalhos não garante que Netflix, YouTube ou Premiere permitam login ou reprodução no WebView. Esses serviços podem exigir aplicativos oficiais, DRM/Widevine ou versões recentes do Android System WebView.
- O botão Transmitir apenas abre configurações de transmissão oferecidas pelo firmware; não implementa um receptor Chromecast/AirPlay.
- O app não contorna DRM, autenticação ou restrições dos serviços.
- Compatibilidade final depende da versão do Android, WebView e arquitetura da TV. Teste no aparelho antes de considerar o app pronto para uso.
- O aplicativo não substitui atualizações de segurança do sistema operacional.
