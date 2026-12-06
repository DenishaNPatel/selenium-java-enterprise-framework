# Selenium + Java Test Automation Framework

A UI test automation framework built with Selenium 4, Java 17, TestNG and Maven. It targets [Sauce Demo](https://www.saucedemo.com/), a public demo shop, and exists to show how I structure a Selenium suite so it stays readable, thread-safe and easy to configure as it grows.

> Work in progress: the framework is built step by step, and the [roadmap](#roadmap) shows what exists today. The sibling project, a [Playwright + TypeScript framework](https://github.com/DenishaNPatel/playwright-ts-e2e-framework), takes a different approach to the same problems.

## What this demonstrates so far

- **Layered design:** configuration, driver management, page objects and tests are separate, each with one job.
- **Thread-safe browser handling:** one `WebDriver` per thread via `ThreadLocal`, ready for parallel runs.
- **Configuration without code changes:** browser, headless mode, URL and wait time can be overridden from the command line or the environment.
- **Explicit waits only:** no `Thread.sleep()`, no implicit waits. Every wait names the condition it waits for.
- **Readable tests:** page objects return the next page, so a test reads like the user's journey.

## Tech stack

| Tool | Purpose |
|---|---|
| Java 17 | Language |
| Selenium WebDriver 4 | Browser automation (Selenium Manager downloads the driver automatically) |
| TestNG 7 | Test runner and assertions |
| Maven | Build and dependency management |

Exact versions are pinned as properties at the top of [`pom.xml`](pom.xml).

## Architecture

```mermaid
flowchart LR
    T[Tests] --> P[Page objects<br/>Login, Inventory, Cart]
    P --> B[BasePage<br/>explicit waits]
    T --> BT[BaseTest<br/>browser lifecycle]
    BT --> M[DriverManager<br/>ThreadLocal driver]
    B --> M
    M --> F[DriverFactory<br/>Chrome, Firefox, Edge]
    F --> C[Config<br/>properties, env, -D flags]
```

Tests never create browsers or write locators. They ask a page object to act, and page objects wait for the result of each action before returning.

## Project structure

```
src/
  main/
    java/com/qaportfolio/framework/
      base/       BaseTest (browser lifecycle), BasePage (waits and shared actions)
      config/     Browser (supported browsers), Config (settings and overrides)
      data/       User (published demo accounts)
      driver/     DriverFactory (creates browsers), DriverManager (one driver per thread)
      pages/      LoginPage, InventoryPage, CartPage
    resources/
      config.properties    default settings
  test/
    java/com/qaportfolio/tests/
      BrowserTest, LoginTest, InventoryTest, CartTest
```

Framework code lives in `src/main` and tests in `src/test`, the way a shared framework is packaged in a real team.

## Getting started

**Prerequisites**

| Requirement | Version |
|---|---|
| JDK | 17 or newer |
| Maven | 3.9 or newer |
| Google Chrome | Current (Firefox or Edge if you run those) |

Run the tests on the same operating system where the browser is installed. Selenium opens a real browser window.

```bash
git clone https://github.com/DenishaNPatel/selenium-java-enterprise-framework
cd selenium-java-enterprise-framework
mvn clean test
```

The first run downloads dependencies, which takes a minute or two.

## Running the tests

| Command | What it does |
|---|---|
| `mvn clean test` | Runs everything in Chrome |
| `mvn clean test -Dheadless=true` | Runs without a visible window |
| `mvn clean test -Dbrowser=firefox` | Runs in Firefox (or `edge`) |
| `mvn test -Dtest=LoginTest` | Runs one test class |
| `mvn test -Dtest=InventoryTest#showsAllProducts` | Runs one test method |

Reports are written to `target/surefire-reports/`.

## Configuration

Each setting is resolved in this order, and the first match wins:

1. JVM system property: `mvn test -Dbrowser=firefox`
2. Environment variable: dots become underscores and the name is upper case, so `browser` is `BROWSER` and `base.url` is `BASE_URL`
3. Defaults in [`config.properties`](src/main/resources/config.properties)

| Setting | Default | Meaning |
|---|---|---|
| `browser` | `chrome` | `chrome`, `firefox` or `edge` |
| `headless` | `false` | Run without a window |
| `base.url` | `https://www.saucedemo.com/` | Application under test |
| `wait.seconds` | `10` | Maximum explicit wait per condition |
| `grid.url` | empty | Selenium Grid address. Empty means run locally. |

Invalid values fail immediately with a clear message. For example, `-Dbrowser=chorme` stops with `Unsupported browser 'chorme'. Use one of: chrome, firefox, edge`, not with an error from deep inside Selenium.

## Test suites

| Class | Tests | What it covers |
|---|---|---|
| `BrowserTest` | 8 | Browser name parsing: valid names in any case, and rejection of unknown names. Needs no browser. |
| `LoginTest` | 4 | Successful login, locked-out user, wrong password and empty username |
| `InventoryTest` | 4 | Product list, adding and removing products, cart badge count |
| `CartTest` | 2 | Added products appear in the cart, and a new cart is empty |

**18 tests in total.** Two of them (login and add-to-cart) are tagged `smoke` for the suite split planned in a later step.

## Design decisions

| Decision | Why | Trade-off |
|---|---|---|
| **`ThreadLocal<WebDriver>` instead of a static driver** | Tests running in parallel never share a browser | Every test must go through `DriverManager` |
| **Factory separate from the holder** | One class creates drivers, another owns their lifecycle | Two classes instead of one |
| **Config order: system property, then environment, then file** | The same code runs locally and in CI with no edits | A little more code than reading a single file |
| **No implicit wait** | Mixing implicit and explicit waits gives unpredictable timeouts | Every wait must be written