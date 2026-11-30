# Mobile Analytics

## Integrating the library
1. Implement the `EventSender` and `ViewIdProvider` interfaces
2. Create a singleton instance of the `Tracker` class
3. Pass the generated event identifier objects to the `Tracker` instance `trackEvent` method

The `sendEvent` method will be called on a background thread by the `Tracker` class.

## Adding an event

New events are added to the *shared* module inside the *commonMain* folder

1. Create an interface/class and annotate it with the relevant annotation (See below)
2. Run `gradlew build`
3. Commit newly created interface/class as well as the generated/updated json file in the resources folder
 **NB! If the json file is not committed the event id might change causing the analytics data to become corrupted!**

## Auto-merge of event merge requests

After the MR pipeline succeeds, the `Analytics-Auto-Merge` Jenkins job reviews merge requests to `main` that only add events. It can approve and merge them without a human reviewer.

A merge request qualifies when all of these are true:
- It only modifies existing `shared/src/commonMain/kotlin/mega/privacy/mobile/analytics/event/*Events.kt` files and `shared/src/commonMain/resources/*.json` files. A new, deleted or renamed file, or any other path, goes to a human.
- It is based on the tip of `main`. If it is behind, the job rebases it once (in the `approve` and `merge` modes) and waits for the new pipeline.
- The merge request title and every commit title start with a Jira key and a space, or a Jira key, a colon and a space, for example `AND-12345 Add the album analytics events` or `IOS-12345: Add the album analytics events`. No commit unlocks the event ID or event API checks.
- The JSON files only get new IDs in 0..999. `LegacyEvent.json` does not change, and no `@LegacyEvent` or `@Exclude` is added.
- The events are only added. No existing event is removed, renamed or changed.
- It adds at most 40 events, and its diff has at most 1,500 lines.
- The AI review, with the `analytics-event-review` skill, finds no critical and no major issue.

The job posts one note with the result, the Android and iOS IDs of the added events, and the AI report. If a human must review the merge request, the job adds the `Analytics needs review` label.

To keep your merge request for a human, add the `Analytics manual review` label.

The job has four modes: `off` does nothing; `shadow` only posts the note, with "would auto-merge: yes/no"; `approve` also approves qualifying merge requests, and a human merges them; `merge` also merges them. The setup is described at the end of `jenkinsfile/auto_merge.groovy`.

## Examples
The below examples can also be found in the `Examples.kt` file in the `shared` module
```
/**
* Excluded class
*
* Any class decorated with [Exclude] will not be generated.
* [Exclude] can also be applied to a file to exclude all classes in that file
  */
  @Exclude
  @ScreenViewEvent
  interface ExcludedClass

/**
* Example button press
*
* Generated event type is object
* Event name will the [interface name], event class will be [interface name + "Event"]
*
* Button name is required
* Screen and Dialog names are optional
  */
  @ButtonPressEvent(buttonName = "ButtonName", screen = "ScreenName", dialog = "DialogName")
  interface ExampleButtonPress

/**
* Example dialog displayed
*
* Generated event type is object
* Event name will the [interface name], event class will be [interface name + "Event"]
*
* Dialog name is required
* Screen name is optional
  */
  @DialogDisplayedEvent(dialog = "DialogName", screen = "ScreenName")
  interface ExampleDialogDisplayed

/**
* Example simple general event
*
* Generated event type is object
* Event name will the [interface name], event class will be [interface name + "Event"]
  */
  @GeneralEvent
  interface ExampleSimpleGeneralEvent

/**
* Example complex general event
*
* Generated event type is class
* Event name will the [class name], event class will be [class name + "Event"]
*
* Any Parameters defined will be added as parameters to the class. Values passed at runtime will
* be added to the json payload map using the parameter name as key. Supported types are
* primitives as well as lists and maps. All other types will be represented by their toString()
* value.
*
* Parameters annotated with @StaticValue will not be added to class parameters, only to the json
* payload map.
*
* Below example will generate the following:
* class ExampleComplexGeneralEventEvent: GeneralEventIdentifier(
*           val foo: String?,
*           val bar: Int,
*      ){
*           ...
*           override val info: Map<String, Any?> = mapOf(
*           "foo" to foo,
*           "bar" to bar,
*           "fooBar" to "22"
*           )
*           ...
*      }
*/
@GeneralEvent
class ExampleComplexGeneralEvent(
val foo: String?,
val bar: Int,
@StaticValue("22")
val fooBar: Int, //Type does not matter, this will always default to string.
)

/**
* Example simple item selected event
*
* Generated event type is object
* Event name will the [interface name], event class will be [interface name + "Event"]
  */
  @ItemSelectedEvent
  interface ExampleSimpleItemSelected

/**
* Example complex item selected event
*
* Generated event type is class
* Event name will the [class name], event class will be [class name + "Event"]
*
* Any Parameters defined will be added as parameters to the class. Values passed at runtime will
* be added to the json payload map using the parameter name as key. Supported types are
* primitives as well as lists and maps. All other types will be represented by their toString()
* value.
*
* Parameters annotated with @StaticValue will not be added to class parameters, only to the json
* payload map.
*
* Below example will generate the following:
* class ExampleComplexItemSelectedEvent: ItemSelectedEventIdentifier(
*           val foo: String?,
*           val bar: Int,
*      ){
*           ...
*           override val info: Map<String, Any?> = mapOf(
*           "foo" to foo,
*           "bar" to bar,
*           "fooBar" to "22"
*           )
*           ...
*      }
*/
@ItemSelectedEvent
class ExampleComplexItemSelected(
val foo: String?,
val bar: Int,
@StaticValue("22")
val fooBar: Int, //Type does not matter, this will always default to string.
)

/**
* Example menu item selected
*
* Generated event type is object
* Event name will the [interface name], event class will be [interface name + "Event"]
*
* Menu item name is required
* Menu type is required. Options are
*  [MenuItemEvent.MenuType.Toolbar]
*  [MenuItemEvent.MenuType.Item]
* Screen name is optional
  */
  @MenuItemEvent(
  menuItem = "MenuItemName",
  menuType = MenuItemEvent.MenuType.Toolbar,
  screen = "ScreenName"
  )
  interface ExampleMenuItemSelected

/**
* Example navigation
*
* Generated event type is object
* Event name will the [interface name], event class will be [interface name + "Event"]
*
* Destination name is required
* Navigation element type is required. Options are:
*  [NavigationEvent.NavigationElementType.Bottom]
*  [NavigationEvent.NavigationElementType.Drawer]
*  [NavigationEvent.NavigationElementType.Toolbar]
*  [NavigationEvent.NavigationElementType.System]
*  [NavigationEvent.NavigationElementType.Other]
   */
   @NavigationEvent(
   destination = "DestinationName",
   navigationElementType = NavigationEvent.NavigationElementType.Drawer
   )
   interface ExampleNavigation

/**
* Example notification
*
* Generated event type is object
* Event name will the [interface name], event class will be [interface name + "Event"]
  */
  @NotificationEvent
  interface ExampleNotification

/**
* Example screen view event
*
* Generated event type is object
* Event name will the [interface name] - Use the screen name as interface name
* Event class will be [interface name + "Event"]
  */
  @ScreenViewEvent
  interface ExampleScreen

/**
* Example tab selected event
*
* Generated event type is object
* Event name will the [interface name], event class will be [interface name + "Event"]
*
* Screen name is required
* Tab name is required
  */
  @TabSelectedEvent(screenName = "Screen Name", tabName = "Tab name")
  interface ExampleTabSelected
```