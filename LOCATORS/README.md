# E-Commerce Application – Selenium Locators Practice

## Project Overview
This project focuses on practicing different Selenium WebDriver locators to identify and interact with web elements in an e-commerce application using Java.

## Locators Practiced

### 1. ID
- Identifies an element using its unique ID attribute.
- Syntax: `By.id("elementId")`
- Example: `driver.findElement(By.id("username"));`

### 2. Name
- Locates elements using the name attribute.
- Syntax: `By.name("elementName")`
- Example: `driver.findElement(By.name("password"));`

### 3. Class Name
- Identifies elements using their class attribute.
- Syntax: `By.className("className")`
- Example: `driver.findElement(By.className("login-button"));`

### 4. Tag Name
- Locates elements using HTML tag names.
- Syntax: `By.tagName("tagName")`
- Example: `driver.findElements(By.tagName("input"));`

### 5. Link Text
- Identifies hyperlinks using their complete visible text.
- Syntax: `By.linkText("linkText")`
- Example: `driver.findElement(By.linkText("Contact Us"));`

### 6. Partial Link Text
- Locates hyperlinks using a part of their visible text.
- Syntax: `By.partialLinkText("partialText")`
- Example: `driver.findElement(By.partialLinkText("Contact"));`

### 7. CSS Selector
- Identifies elements using CSS selector patterns.
- Syntax: `By.cssSelector("selector")`
- Examples:
  - ID: `#username`
  - Class: `.login-button`
  - Attribute: `input[type='text']`
  - Multiple attributes: `input[name='email'][type='text']`

### 8. XPath
- Locates elements using XML/HTML document structure and attributes.
- Syntax: `By.xpath("xpathExpression")`
- Examples:
  - Basic XPath: `//input[@id='username']`
  - Multiple attributes: `//input[@name='email' and @type='text']`
  - Text-based XPath: `//button[text()='Login']`
  - Contains: `//button[contains(text(),'Login')]`
  - Starts-with: `//input[starts-with(@id,'user')]`

## XPath Axes Practiced

| XPath Axis | Usage | Example |
|---|---|---|
| `parent` | Selects the parent element | `//input[@id='email']/parent::div` |
| `child` | Selects direct child elements | `//div[@id='login']/child::input` |
| `ancestor` | Selects all ancestors | `//input[@id='email']/ancestor::form` |
| `descendant` | Selects all descendants | `//div[@id='login']/descendant::input` |
| `following-sibling` | Selects following siblings | `//label[text()='Email']/following-sibling::input` |
| `preceding-sibling` | Selects preceding siblings | `//input[@id='email']/preceding-sibling::label` |
| `following` | Selects elements after the current element | `//input[@id='email']/following::button` |
| `preceding` | Selects elements before the current element | `//button[@id='login']/preceding::input` |

## Additional XPath Techniques
- Absolute XPath and Relative XPath.
- AND and OR operators.
- Text-based element identification.
- Contains() and starts-with() functions.
- Index-based XPath.
- XPath using multiple attributes.

## Key Learning Outcomes
- Practiced all eight Selenium locator strategies.
- Identified web elements using attributes and visible text.
- Created CSS selectors and XPath expressions.
- Practiced XPath axes for navigating between related elements.
- Improved element identification skills for real-world web automation.

## Author
**Sandhya Anekalla**

