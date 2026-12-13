package io.github.mangi.eta.ui.components

import io.github.mangi.eta.ui.flat.MiuixIcons
import io.github.mangi.eta.ui.flat.Alarm
import io.github.mangi.eta.ui.flat.Annotation
import io.github.mangi.eta.ui.flat.BookCourseSchedule
import io.github.mangi.eta.ui.flat.Clear
import io.github.mangi.eta.ui.flat.Computer
import io.github.mangi.eta.ui.flat.Contacts
import io.github.mangi.eta.ui.flat.Date
import io.github.mangi.eta.ui.flat.DigitalStatistics
import io.github.mangi.eta.ui.flat.Document
import io.github.mangi.eta.ui.flat.Download
import io.github.mangi.eta.ui.flat.Edit
import io.github.mangi.eta.ui.flat.File
import io.github.mangi.eta.ui.flat.Folder
import io.github.mangi.eta.ui.flat.Forward
import io.github.mangi.eta.ui.flat.GlobalVpn
import io.github.mangi.eta.ui.flat.GridView
import io.github.mangi.eta.ui.flat.HapticIntensity
import io.github.mangi.eta.ui.flat.Image
import io.github.mangi.eta.ui.flat.Key
import io.github.mangi.eta.ui.flat.Keyboard
import io.github.mangi.eta.ui.flat.Layers
import io.github.mangi.eta.ui.flat.Location
import io.github.mangi.eta.ui.flat.Maintenance
import io.github.mangi.eta.ui.flat.MemoryFunction
import io.github.mangi.eta.ui.flat.Mic
import io.github.mangi.eta.ui.flat.MoreConnections
import io.github.mangi.eta.ui.flat.Music1
import io.github.mangi.eta.ui.flat.MyDevice
import io.github.mangi.eta.ui.flat.Notes
import io.github.mangi.eta.ui.flat.Notifications
import io.github.mangi.eta.ui.flat.Paste
import io.github.mangi.eta.ui.flat.Phone
import io.github.mangi.eta.ui.flat.Play
import io.github.mangi.eta.ui.flat.Processor
import io.github.mangi.eta.ui.flat.Replace
import io.github.mangi.eta.ui.flat.Scan
import io.github.mangi.eta.ui.flat.ScreenCapture
import io.github.mangi.eta.ui.flat.Search
import io.github.mangi.eta.ui.flat.Security2
import io.github.mangi.eta.ui.flat.Settings
import io.github.mangi.eta.ui.flat.SharedMembers
import io.github.mangi.eta.ui.flat.SmallWindow
import io.github.mangi.eta.ui.flat.Sort1
import io.github.mangi.eta.ui.flat.Store
import io.github.mangi.eta.ui.flat.VolumeUp
import io.github.mangi.eta.ui.flat.Waiting
import io.github.mangi.eta.ui.flat.Widget
import io.github.mangi.eta.ui.flat.Wlan
import io.github.mangi.eta.ui.flat.VariableSymbol

internal fun iconForTool(toolId: String): VariableSymbol = when (toolId) {
    "observe", "observe_screen" -> MiuixIcons.Symbol.Scan
    "click", "tap", "tap_element" -> MiuixIcons.Symbol.HapticIntensity
    "tap_area" -> MiuixIcons.Symbol.Location
    "long_press", "long_press_element" -> MiuixIcons.Symbol.HapticIntensity
    "swipe" -> MiuixIcons.Symbol.Sort1
    "scroll", "scroll_element" -> MiuixIcons.Symbol.Sort1
    "clipboard", "paste_text" -> MiuixIcons.Symbol.Paste
    "get_clipboard", "set_clipboard" -> MiuixIcons.Symbol.Paste
    "type_text", "input_text" -> MiuixIcons.Symbol.Keyboard
    "replace_text" -> MiuixIcons.Symbol.Replace
    "clear_text" -> MiuixIcons.Symbol.Clear
    "wait", "wait_text", "wait_for_text", "wait_for_package" -> MiuixIcons.Symbol.Waiting
    "search_apps" -> MiuixIcons.Symbol.Search
    "get_current_context" -> MiuixIcons.Symbol.MyDevice
    "open_app", "launch_app" -> MiuixIcons.Symbol.GridView
    "open_uri" -> MiuixIcons.Symbol.Forward
    "browser_use", "网页浏览", "網頁瀏覽", "Web browsing", "Browse web" -> MiuixIcons.Symbol.GlobalVpn
    "web_search", "web_search_call", "网页搜索", "網頁搜尋", "Web search" -> MiuixIcons.Symbol.Search
    "browser_read" -> MiuixIcons.Symbol.BookCourseSchedule
    "fetch_url" -> MiuixIcons.Symbol.Document
    "browser_interact" -> MiuixIcons.Symbol.HapticIntensity
    "browser_screenshot" -> MiuixIcons.Symbol.ScreenCapture
    "file_search", "file_search_call", "文件搜索", "檔案搜尋", "File search" -> MiuixIcons.Symbol.Search
    "code_interpreter", "code_interpreter_call", "代码执行", "程式碼執行", "Code execution", "Code interpreter" ->
        MiuixIcons.Symbol.Processor
    "computer", "computer_call", "计算机操作", "電腦操作", "Computer use" -> MiuixIcons.Symbol.Computer
    "image_generation", "image_generation_call", "generate_image", "图像生成", "影像生成", "圖片生成", "Image generation" ->
        MiuixIcons.Symbol.Image
    "mcp_call", "MCP 工具", "MCP tool" -> MiuixIcons.Symbol.MoreConnections
    "memory_get", "memory_write", "character_memory_get", "character_memory_write" ->
        MiuixIcons.Symbol.MemoryFunction
    "release_gui" -> MiuixIcons.Symbol.MyDevice
    "present_to_user" -> MiuixIcons.Symbol.Forward
    "press_key" -> MiuixIcons.Symbol.Keyboard
    "open_system_panel" -> MiuixIcons.Symbol.SmallWindow
    "read_image" -> MiuixIcons.Symbol.Image
    "skills_list", "skills_read", "skills_read_resource",
    "skills_list_curated", "skills_inspect_github", "skills_install_from_github",
        -> MiuixIcons.Symbol.Widget
    "set_alarm", "set_timer", "list_alarms", "list_active_timers" ->
        MiuixIcons.Symbol.Alarm
    "device_status", "set_device_state", "get_device_environment" ->
        MiuixIcons.Symbol.MyDevice
    "network_info", "wifi_credentials" -> MiuixIcons.Symbol.Wlan
    "media_control" -> MiuixIcons.Symbol.Play
    "set_volume" -> MiuixIcons.Symbol.VolumeUp
    "top_memory_apps", "top_storage_apps" -> MiuixIcons.Symbol.Layers
    "read_sms_code" -> MiuixIcons.Symbol.Key
    "recent_notifications", "search_notification_history" -> MiuixIcons.Symbol.Notifications
    "get_setting", "set_setting" -> MiuixIcons.Symbol.Settings
    "inspect_app", "app_state_control" -> MiuixIcons.Symbol.Security2
    "get_logcat" -> MiuixIcons.Symbol.File
    "get_current_location", "search_saved_places" -> MiuixIcons.Symbol.Location
    "get_health_summary" -> MiuixIcons.Symbol.DigitalStatistics
    "recent_app_activity", "app_usage_summary" -> MiuixIcons.Symbol.DigitalStatistics
    "search_calendar_events" -> MiuixIcons.Symbol.Date
    "search_contacts" -> MiuixIcons.Symbol.Contacts
    "search_call_history" -> MiuixIcons.Symbol.Phone
    "search_messages" -> MiuixIcons.Symbol.Annotation
    "search_media", "search_qq_chat_images", "search_wechat_chat_images" ->
        MiuixIcons.Symbol.Image
    "search_audio" -> MiuixIcons.Symbol.Music1
    "search_recordings", "search_coloros_recordings", "search_recording_summaries" ->
        MiuixIcons.Symbol.Mic
    "search_files" -> MiuixIcons.Symbol.Folder
    "search_downloads" -> MiuixIcons.Symbol.Download
    "search_clipboard_history" -> MiuixIcons.Symbol.Paste
    "search_notes", "search_coloros_notes" -> MiuixIcons.Symbol.Notes
    "search_system_memories", "search_coloros_memories" -> MiuixIcons.Symbol.MemoryFunction
    "search_personal_orders" -> MiuixIcons.Symbol.Store
    "terminal", "terminal_job", "terminal_daemon", "run_command" -> MiuixIcons.Symbol.Computer
    "subagent", "subagent_profile" -> MiuixIcons.Symbol.SharedMembers
    "read_file", "stat_file" -> MiuixIcons.Symbol.File
    "write_file", "edit_file" -> MiuixIcons.Symbol.Edit
    "list_directory", "glob_files", "grep_files" -> MiuixIcons.Symbol.Folder
    else -> when {
        toolId in io.github.mangi.eta.agent.context.PersonalSearchTools.names -> MiuixIcons.Symbol.DigitalStatistics
        toolId in io.github.mangi.eta.agent.model.catalog.AgentPhoneToolCatalog.names -> when {
            "calendar" in toolId -> MiuixIcons.Symbol.Date
            "alarm" in toolId -> MiuixIcons.Symbol.Alarm
            "note" in toolId -> MiuixIcons.Symbol.Notes
            else -> MiuixIcons.Symbol.MyDevice
        }
        toolId.startsWith("mcp_") -> MiuixIcons.Symbol.MoreConnections
        else -> MiuixIcons.Symbol.Maintenance
    }
}
