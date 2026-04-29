# TripStacc Automation - Teams Integration Setup Guide

## What was added to your YAML file:

### ✅ Enhanced Features Added:
1. **Teams Notification Parameter**: Added `enable_teams_notification` parameter to control when to send notifications
2. **Variable Group Integration**: Added support for secure Teams webhook URL storage
3. **Test Summary Generation**: Automatic parsing of Cucumber JSON reports to extract test statistics
4. **Rich Teams Messages**: Formatted Teams cards with comprehensive test results
5. **Additional Artifacts**: Publishing Cucumber reports for downloadable links
6. **Error Handling**: Comprehensive error handling and fallback messages

### ✅ Teams Message Includes:
- ✅/❌ Success/Failure status with color coding
- Environment and Browser information
- Total Features and Scenarios count
- Pass/Fail/Skip counts with pass rate percentage
- Test duration and build information
- Direct links to Pipeline and Report downloads

---

## 🚀 Quick Start - Continue from where you are:

### You're currently in Azure DevOps Variable Group creation - Perfect! 

**Here's what to do right now based on your screen:**

1. **✅ First, do you have your Teams webhook URL?** 
   - If **NO**: Use **Power Automate** (Method 1 in Step 1) since Teams Workflows doesn't have webhook triggers
   - If **YES**: Make sure it's a current webhook URL that works in 2026
   - **Reality**: Microsoft moved webhook functionality out of Teams Workflows

2. **Change the name** from "New variable group 28-Apr" to: `notification-settings`

3. **Click "+ Add"** in the Variables section

4. **Add the variable**:
   - **Name**: `teams-webhook-url` 
   - **Value**: (your Teams webhook URL)
   - **Click the lock icon** 🔒 to make it secret

5. **Click "Save"** at the top

6. **Then go to "Pipeline permissions" tab** and add your pipeline

---

## 🔧 Setup Instructions:

### Step 1: Create Teams Webhook (2026 Working Methods)

**Method 1: Power Automate (Most Reliable)**
1. **Go to Power Automate** (https://flow.microsoft.com)
2. **Create** → **Instant cloud flow**
3. **Choose trigger**: **"When an HTTP request is received"**
4. **Add action**: **"Post message in a chat or channel"**
5. **Configure**:
   - **Team**: Your team
   - **Channel**: Your notification channel
   - **Message**: Use dynamic content from HTTP body
     - Click in the Message field
     - Select "Dynamic content" tab
     - Choose "body" from the HTTP request trigger
     - This will insert the JSON payload from your Azure DevOps pipeline
6. **Save** and **copy the HTTP POST URL**

**Method 2: Channel Connectors (If Available)**
1. **In Teams channel** → **⋯ menu** → **"Manage channel"**
2. **Settings** tab → **"Connectors"**
3. **Look for**: "Incoming Webhook" or "HTTP Connector"
4. **If found**, configure and get webhook URL

**Method 3: Teams Admin Center**
1. **Ask your Teams admin** to enable webhook connectors
2. **Or check** if your organization has custom webhook solutions

> **Reality Check**: Microsoft has moved webhook functionality to Power Automate in 2026.
> Teams Workflows may not have webhook triggers available in all organizations.

> **Webhook URL format**: `https://prod-xx.office.com/...` (Power Automate) or `https://outlook.office.com/...` (if connectors still work)

### Step 2: Configure Azure DevOps Variable Group

1. **In Azure DevOps**, go to **Pipelines > Library** (you're already here! ✅)
2. **Change the Variable group name** from "New variable group 28-Apr" to: `notification-settings`
3. **Add a description** (optional): "Teams webhook configuration for TripStacc Automation"
4. **In the Variables section**, **click the "+ Add" button**
5. **Add your webhook variable**:
   - **Name**: `teams-webhook-url`
   - **Value**: (paste your Teams webhook URL from Step 1)
   - **Click the lock icon** 🔒 to mark it as secret (this hides the value)
6. **Click "Save"** at the top

### Step 3: Grant Pipeline Access to Variable Group

1. **After saving the variable group**, click on the **"Pipeline permissions"** tab (next to "Variable group")
2. **Click the "+" button** (Add pipeline)
3. **Select your TripStacc pipeline** from the dropdown
4. **Click "Add"** to grant access
5. **Verify** the pipeline appears in the permissions list

> **Alternative method**: The pipeline will automatically request access when it first tries to use the variable group, and you can approve it then.

---

## 🚀 Testing the Setup:

1. **Run your pipeline** with `enable_teams_notification` set to `true`
2. **Check the pipeline logs** in the "Send Teams Notification" step
3. **If setup is correct**: You'll see "✅ Teams notification sent successfully!"
4. **If setup is missing**: You'll see setup instructions in the logs
5. **Check your Teams channel** for the notification

---

## 📱 Teams Message Preview:

```
🚀 TripStacc Automation Test Results

✅ SUCCESS - Build #20240428.1
QA Environment | CHROME Browser

🌍 Environment    QA
🌐 Browser        CHROME  
📁 Features       5
🎬 Total Scenarios 25
✅ Passed         23
❌ Failed         2
⏭️ Skipped        0
📊 Pass Rate      92%
⏱️ Duration       120.5 seconds
📅 Build Date     2024-04-28 14:30:25

[🔍 View Pipeline Details] [📊 Download Reports]
```

---

## 🛠️ Troubleshooting:

### Issue: "Variable group not found"
- **Solution**: Ensure the variable group is named exactly `notification-settings`

### Issue: "teams-webhook-url variable not found"
- **Solution**: Ensure the variable name is exactly `teams-webhook-url` (with hyphens)

### Issue: "Teams notification not appearing"
- **Solution**: Check if the webhook URL is valid and the Teams channel exists
- **Check**: Ensure you're using the new Workflows webhook URL (starts with `https://prod-xx.office.com/workflows/`)
- **Verify**: The workflow is active in Teams

### Issue: "Test summary shows 0 values"
- **Solution**: Ensure Cucumber JSON reports are being generated in `target/cucumber-reports/cucumber.json`

### Issue: "When a webhook request is received" trigger not visible
- **Solution**: Microsoft moved webhook functionality to Power Automate in 2026
- **Use**: Power Automate with "When an HTTP request is received" trigger instead
- **Alternative**: Check if your organization has webhook connectors enabled in channel settings

### Issue: "We didn't find any matches" when searching for webhook template
- **Solution**: Use Power Automate instead of Teams Workflows for webhooks
- **Check**: Channel Settings → Connectors for any remaining webhook options
- **Reality**: Teams Workflows doesn't include webhook triggers in most 2026 installations

### Issue: "HTTP 400/404 error when sending to Teams"
- **Solution**: The old Incoming Webhook URLs expired on Dec 31, 2025. Create a new workflow webhook using Step 1.

### Issue: "Workflow not triggering in Teams"
- **Solution**: Ensure the webhook payload format matches what the workflow expects
- **Check**: The workflow is active and not paused in Teams

---

## 🔄 Pipeline Flow:

1. **Run Tests** → Generate Cucumber JSON
2. **Parse Results** → Extract test statistics  
3. **Publish Artifacts** → Make reports downloadable
4. **Send Teams Notification** → Rich message with results and links

---

## 📝 Notes:

- Teams notifications are sent for **ALL** pipeline runs (success and failure)
- The webhook URL is stored securely in Azure DevOps variable groups
- Test summary is automatically generated from Cucumber JSON reports
- Pipeline continues even if Teams notification fails
- Rich formatting includes emojis, colors, and action buttons

---

## 🎯 Complete the setup from your current screen:

**Right now, you need to:**

1. **Get Teams webhook URL** from **Power Automate** (not Teams Workflows - they don't have webhook triggers)
2. **Change variable group name** to `notification-settings`
3. **Click "+ Add"** to add a variable  
4. **Add**:
   - **Name**: `teams-webhook-url`
   - **Value**: Your Power Automate webhook URL
   - **Lock it** 🔒 (make secret)
5. **Save** and set **pipeline permissions**
6. **Run your pipeline** to test!

**Expected webhook URL format**: `https://prod-xx.office.com/workflows/...` (Power Automate)

You're very close to having Teams notifications working! 🚀











