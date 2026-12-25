# WaterVR

**VR que flui.** Transforma um celular Android em headset de realidade virtual: sala com navegador, tela do PC, jogo de ritmo e mãos pela câmera.

Versão modificada do [StormVR 0.5](https://github.com/oluke0f-art/StormVR), criado por **OLUKE**. Projeto independente, sem vínculo com o autor original.

**[⬇️ Baixar a versão beta](https://github.com/qwerty-125/WaterVR/releases)**

> **Beta.** Pode falhar. Foi testado em um único modelo de celular, o Galaxy S20 FE 5G com Android 13.

| Tela inicial | Sala VR |
|---|---|
| <img src="docs/imagens/inicio.png" width="220" alt="Tela inicial do WaterVR, com o cartão do SteamVR e o menu de baixo"> | <img src="docs/imagens/sala-vr.png" width="560" alt="Sala VR vista pelos dois olhos, com o menu de aplicativos e os lasers"> |

*Imagens feitas em um emulador.*

## Instalar
1. Precisa de Android 8 ou mais novo e de um processador ARM.
2. Baixe o arquivo `.apk` na [página de versões](https://github.com/qwerty-125/WaterVR/releases) e abra no celular. O Android vai pedir para liberar a instalação por fora da loja.
3. Quem usou uma versão de teste (0.x) precisa desinstalá-la antes, porque a assinatura mudou. As configurações são perdidas.

## O que mudou em relação ao StormVR 0.5
- **Mãos:** acompanhamento mais estável, gestos, laser com mira, descanso quando não há mãos à vista.
- **Controle (gamepad):** laser pelos analógicos ou pelo movimento, vibração, sensibilidade ajustável e botões com função à escolha.
- **Digitação por voz** no teclado da sala, com opção de teclado apenas por voz.
- **Conforto:** protetores contra luz intensa e luz azul, filtros de movimento.
- **Segurança:** aviso de limite da área e aviso de obstáculos.
- **Calor:** a proteção reduz o esforço do celular e pausa a câmera quando ele esquenta.
- **Diagnóstico** da sessão, com relatório sem IP nem nome da rede.

## Cuidados
- **O aviso de obstáculos não substitui a sua atenção.** Ele pode não ver paredes, móveis, pessoas e escadas. Use sentado ou com a área livre.
- O celular esquenta. Pare se ele ficar desconfortável ao toque.
- Pare se sentir enjoo ou incômodo nos olhos.

## Usar com o PC (SteamVR)
O aplicativo conversa com o [driver do StormVR 0.5](https://github.com/oluke0f-art/StormVR/releases/tag/v0.5), que é baixado na página do autor original. Para ver a imagem do PC, é preciso também o Sunshine ou o Apollo.

Atenção: esse driver abre um painel web na porta 8787, **sem senha e visível para a rede local**. Use só em redes em que você confia.

## Limitações conhecidas
- Sem suporte à S Pen: o componente da Samsung é proprietário.
- O modo 6DoF é experimental e vem desligado.
- A digitação por voz usa o serviço de voz instalado no celular, que pode enviar o áudio para a internet.
- Na primeira vez que as mãos são ligadas, o aplicativo baixa o modelo de reconhecimento de um servidor do Google.

## O que há neste repositório
- `WaterVR/`: o aplicativo WaterVR.
- `Source/`: o código original publicado pelo StormVR, sem alterações.
- `README_StormVR.md`: a apresentação original do StormVR.

## Compilar
Precisa do JDK 21 e do Android SDK 35.
```
cd WaterVR
./gradlew :app:assembleRelease
```
O APK sai sem assinatura. O código Java foi recuperado do APK do StormVR 0.5 e depois modificado, por isso há nomes gerados automaticamente. A biblioteca `libmoonlight-core.so` é a do StormVR 0.5; a fonte dela, tirada do repositório do StormVR, está em `Source/android/moonlightcore/src/main/jni`. As funções exportadas são as mesmas, mas a biblioteca não foi recompilada para confirmar que são idênticas.

## Licença
GNU AGPL v3 (`LICENSE`). Créditos e licenças de terceiros em `WaterVR/app/src/main/assets/licencas`, também acessíveis na tela inicial do aplicativo.

O StormVR foi criado por **OLUKE**: [GitHub](https://github.com/oluke0f-art) · [YouTube](https://www.youtube.com/@OLUKE.F) · [apoiar](https://livepix.gg/oluke). O botão "Me pague um café" do aplicativo leva ao apoio dele, não ao do WaterVR.
