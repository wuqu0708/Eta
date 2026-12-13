package io.github.mangi.eta.ui.flat

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.Alarm
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ArrowDownward
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Cloud
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Compress
import androidx.compose.material.icons.outlined.Computer
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.ContentPaste
import androidx.compose.material.icons.outlined.CreateNewFolder
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.FileCopy
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Forward
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Keyboard
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Memory
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.QuestionMark
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.Router
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Sort
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.Upload
import androidx.compose.material.icons.outlined.VerticalSplit
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.VolumeOff
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material.icons.outlined.Widgets
import androidx.compose.material.icons.outlined.Wifi
import androidx.compose.material.icons.outlined.Work
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter

/**
 * miuix 图标体系的 Material 替代（二改）。
 *
 * 原项目用 `MiuixIcons.Symbol.*`（HyperOS/MIUI 风格的自绘符号），是「米 UI 味」最直观的来源。
 * 这里提供**同名对象与同名属性**，内部换成 Material Icons，调用点一个字都不用改：
 * 只需把 `import io.github.mangi.eta.ui.flat.MiuixIcons` 换成 `import io.github.mangi.eta.ui.flat.MiuixIcons`。
 */
internal object MiuixIcons {

    internal object Symbol {
        val Add = Icons.Outlined.Add
        val AddFolder = Icons.Outlined.CreateNewFolder
        val Ai = Icons.Outlined.AutoAwesome
        val AiWriting = Icons.Outlined.AutoAwesome
        val Alarm = Icons.Outlined.Alarm
        val Annotation = Icons.Outlined.Edit
        val ArrowDown = Icons.Outlined.ArrowDownward
        val Back = Icons.Outlined.ArrowBack
        val BookCourseSchedule = Icons.Outlined.Book
        val Bookmark = Icons.Outlined.BookmarkBorder
        val ChevronBackward = Icons.Outlined.ChevronLeft
        val ChevronForward = Icons.Outlined.ChevronRight
        val Clear = Icons.Outlined.Clear
        val Close1 = Icons.Outlined.Close
        val CollapseList = Icons.Outlined.ExpandLess
        val Compress = Icons.Outlined.Compress
        val Computer = Icons.Outlined.Computer
        val Contacts = Icons.Outlined.AccountCircle
        val Copy = Icons.Outlined.ContentCopy
        val Date = Icons.Outlined.CalendarToday
        val Delete = Icons.Outlined.Delete
        val DigitalStatistics = Icons.Outlined.History
        val Document = Icons.Outlined.FileCopy
        val Download = Icons.Outlined.Download
        val Edit = Icons.Outlined.Edit
        val Error2 = Icons.Outlined.ErrorOutline
        val ErrorCorrection = Icons.Outlined.CheckCircle
        val ExpandLess = Icons.Outlined.ExpandLess
        val ExpandList = Icons.Outlined.ExpandMore
        val Favorites = Icons.Outlined.StarBorder
        val FavoritesFill = Icons.Outlined.Star
        val Feedback2 = Icons.Outlined.HelpOutline
        val File = Icons.Outlined.FileCopy
        val Folder = Icons.Outlined.Folder
        val Forward = Icons.Outlined.Forward
        val GlobalVpn = Icons.Outlined.Cloud
        val GridView = Icons.Outlined.GridView
        val HapticIntensity = Icons.Outlined.Tune
        val Hide = Icons.Outlined.VisibilityOff
        val Image = Icons.Outlined.Image
        val Import = Icons.Outlined.Upload
        val Info = Icons.Outlined.Info
        val Key = Icons.Outlined.Keyboard
        val Keyboard = Icons.Outlined.Keyboard
        val Layers = Icons.Outlined.Layers
        val ListView = Icons.Outlined.List
        val Location = Icons.Outlined.LocationOn
        val Lock = Icons.Outlined.Lock
        val Maintenance = Icons.Outlined.Settings
        val MemoryFunction = Icons.Outlined.Memory
        val Mic = Icons.Outlined.Mic
        val More = Icons.Outlined.MoreVert
        val MoreConnections = Icons.Outlined.Share
        val MoveFile = Icons.Outlined.FileCopy
        val MultiSelect = Icons.Outlined.CheckCircle
        val Music1 = Icons.Outlined.VolumeUp
        val MyDevice = Icons.Outlined.Phone
        val NewMessage = Icons.Outlined.AddCircle
        val NextForward = Icons.Outlined.ArrowForward
        val NoNetwork1 = Icons.Outlined.Wifi
        val Notes = Icons.Outlined.Edit
        val Notifications = Icons.Outlined.Notifications
        val Ok = Icons.Outlined.Check
        val Paste = Icons.Outlined.ContentPaste
        val Pause = Icons.Outlined.Pause
        val Phone = Icons.Outlined.Phone
        val Play = Icons.Outlined.PlayArrow
        val Processor = Icons.Outlined.Memory
        val Prohibit = Icons.Outlined.Cancel
        val QuickNotes = Icons.Outlined.Edit
        val Refresh = Icons.Outlined.Refresh
        val Remove2 = Icons.Outlined.Remove
        val Replace = Icons.Outlined.ContentCopy
        val Report = Icons.Outlined.ErrorOutline
        val Reset = Icons.Outlined.Refresh
        val Rocket = Icons.Outlined.AutoAwesome
        val Router = Icons.Outlined.Router
        val Scan = Icons.Outlined.CameraAlt
        val ScreenCapture = Icons.Outlined.CameraAlt
        val Search = Icons.Outlined.Search
        val SearchBoxClear = Icons.Outlined.Clear
        val Security2 = Icons.Outlined.Security
        val Send = Icons.Outlined.Send
        val Settings = Icons.Outlined.Settings
        val Share = Icons.Outlined.Share
        val SharedMembers = Icons.Outlined.AccountCircle
        val Show = Icons.Outlined.Visibility
        val Sidebar = Icons.Outlined.VerticalSplit
        val SmallWindow = Icons.Outlined.Widgets
        val Sort1 = Icons.Outlined.Sort
        val Store = Icons.Outlined.Work
        val TakePhoto = Icons.Outlined.CameraAlt
        val Tune = Icons.Outlined.Tune
        val VolumeOff = Icons.Outlined.VolumeOff
        val VolumeUp = Icons.Outlined.VolumeUp
        val Waiting = Icons.Outlined.CloudDownload
        val Widget = Icons.Outlined.Widgets
        val Wlan = Icons.Outlined.Wifi
    }
}

/**
 * 与 miuix `rememberSymbolPainter` 同名的替代：接受任意 [ImageVector] 并返回 [Painter]。
 */
@Composable
internal fun rememberSymbolPainter(icon: ImageVector): Painter = rememberVectorPainter(icon)

/**
 * 与 miuix `rememberSymbolVector` 同名的替代：直接返回 [ImageVector] 本身。
 */
@Composable
internal fun rememberSymbolVector(icon: ImageVector): ImageVector = remember(icon) { icon }


/**
 * miuix `VariableSymbol` 的类型别名（二改）。
 *
 * 原项目有 18 处把图标声明为 `VariableSymbol`（miuix 的可变符号，支持权重/填充度插值）。
 * Material Icons 是静态矢量，这里直接用 [ImageVector] 顶上，签名不变。
 */
internal typealias VariableSymbol = ImageVector

/**
 * 直接 import 单个符号形式的兼容（`import ...icon.symbol.Close1` → 这里）。
 *
 * miuix 既支持 `MiuixIcons.Symbol.Close1`，也支持直接 import 符号名单独使用。
 * 这里补齐后者所需的全部顶层属性。
 */
internal val Add: ImageVector get() = Icons.Outlined.Add
internal val AddFolder: ImageVector get() = Icons.Outlined.CreateNewFolder
internal val Ai: ImageVector get() = Icons.Outlined.AutoAwesome
internal val AiWriting: ImageVector get() = Icons.Outlined.AutoAwesome
internal val Alarm: ImageVector get() = Icons.Outlined.Alarm
internal val Annotation: ImageVector get() = Icons.Outlined.Edit
internal val ArrowDown: ImageVector get() = Icons.Outlined.ArrowDownward
internal val Back: ImageVector get() = Icons.Outlined.ArrowBack
internal val BookCourseSchedule: ImageVector get() = Icons.Outlined.Book
internal val Bookmark: ImageVector get() = Icons.Outlined.BookmarkBorder
internal val ChevronBackward: ImageVector get() = Icons.Outlined.ChevronLeft
internal val ChevronForward: ImageVector get() = Icons.Outlined.ChevronRight
internal val Clear: ImageVector get() = Icons.Outlined.Clear
internal val Close1: ImageVector get() = Icons.Outlined.Close
internal val CollapseList: ImageVector get() = Icons.Outlined.ExpandLess
internal val Compress: ImageVector get() = Icons.Outlined.Compress
internal val Computer: ImageVector get() = Icons.Outlined.Computer
internal val Contacts: ImageVector get() = Icons.Outlined.AccountCircle
internal val Copy: ImageVector get() = Icons.Outlined.ContentCopy
internal val Date: ImageVector get() = Icons.Outlined.CalendarToday
internal val Delete: ImageVector get() = Icons.Outlined.Delete
internal val DigitalStatistics: ImageVector get() = Icons.Outlined.History
internal val Document: ImageVector get() = Icons.Outlined.FileCopy
internal val Download: ImageVector get() = Icons.Outlined.Download
internal val Edit: ImageVector get() = Icons.Outlined.Edit
internal val Error2: ImageVector get() = Icons.Outlined.ErrorOutline
internal val ErrorCorrection: ImageVector get() = Icons.Outlined.CheckCircle
internal val ExpandLess: ImageVector get() = Icons.Outlined.ExpandLess
internal val ExpandList: ImageVector get() = Icons.Outlined.ExpandMore
internal val Favorites: ImageVector get() = Icons.Outlined.StarBorder
internal val FavoritesFill: ImageVector get() = Icons.Outlined.Star
internal val Feedback2: ImageVector get() = Icons.Outlined.HelpOutline
internal val File: ImageVector get() = Icons.Outlined.FileCopy
internal val Folder: ImageVector get() = Icons.Outlined.Folder
internal val Forward: ImageVector get() = Icons.Outlined.Forward
internal val GlobalVpn: ImageVector get() = Icons.Outlined.Cloud
internal val GridView: ImageVector get() = Icons.Outlined.GridView
internal val HapticIntensity: ImageVector get() = Icons.Outlined.Tune
internal val Hide: ImageVector get() = Icons.Outlined.VisibilityOff
internal val Image: ImageVector get() = Icons.Outlined.Image
internal val Import: ImageVector get() = Icons.Outlined.Upload
internal val Info: ImageVector get() = Icons.Outlined.Info
internal val Key: ImageVector get() = Icons.Outlined.Keyboard
internal val Keyboard: ImageVector get() = Icons.Outlined.Keyboard
internal val Layers: ImageVector get() = Icons.Outlined.Layers
internal val ListView: ImageVector get() = Icons.Outlined.List
internal val Location: ImageVector get() = Icons.Outlined.LocationOn
internal val Lock: ImageVector get() = Icons.Outlined.Lock
internal val Maintenance: ImageVector get() = Icons.Outlined.Settings
internal val MemoryFunction: ImageVector get() = Icons.Outlined.Memory
internal val Mic: ImageVector get() = Icons.Outlined.Mic
internal val More: ImageVector get() = Icons.Outlined.MoreVert
internal val MoreConnections: ImageVector get() = Icons.Outlined.Share
internal val MoveFile: ImageVector get() = Icons.Outlined.FileCopy
internal val MultiSelect: ImageVector get() = Icons.Outlined.CheckCircle
internal val Music1: ImageVector get() = Icons.Outlined.VolumeUp
internal val MyDevice: ImageVector get() = Icons.Outlined.Phone
internal val NewMessage: ImageVector get() = Icons.Outlined.AddCircle
internal val NextForward: ImageVector get() = Icons.Outlined.ArrowForward
internal val NoNetwork1: ImageVector get() = Icons.Outlined.Wifi
internal val Notes: ImageVector get() = Icons.Outlined.Edit
internal val Notifications: ImageVector get() = Icons.Outlined.Notifications
internal val Ok: ImageVector get() = Icons.Outlined.Check
internal val Paste: ImageVector get() = Icons.Outlined.ContentPaste
internal val Pause: ImageVector get() = Icons.Outlined.Pause
internal val Phone: ImageVector get() = Icons.Outlined.Phone
internal val Play: ImageVector get() = Icons.Outlined.PlayArrow
internal val Processor: ImageVector get() = Icons.Outlined.Memory
internal val Prohibit: ImageVector get() = Icons.Outlined.Cancel
internal val QuickNotes: ImageVector get() = Icons.Outlined.Edit
internal val Refresh: ImageVector get() = Icons.Outlined.Refresh
internal val Remove2: ImageVector get() = Icons.Outlined.Remove
internal val Replace: ImageVector get() = Icons.Outlined.ContentCopy
internal val Report: ImageVector get() = Icons.Outlined.ErrorOutline
internal val Reset: ImageVector get() = Icons.Outlined.Refresh
internal val Rocket: ImageVector get() = Icons.Outlined.AutoAwesome
internal val Router: ImageVector get() = Icons.Outlined.Router
internal val Scan: ImageVector get() = Icons.Outlined.CameraAlt
internal val ScreenCapture: ImageVector get() = Icons.Outlined.CameraAlt
internal val Search: ImageVector get() = Icons.Outlined.Search
internal val SearchBoxClear: ImageVector get() = Icons.Outlined.Clear
internal val Security2: ImageVector get() = Icons.Outlined.Security
internal val Send: ImageVector get() = Icons.Outlined.Send
internal val Settings: ImageVector get() = Icons.Outlined.Settings
internal val Share: ImageVector get() = Icons.Outlined.Share
internal val SharedMembers: ImageVector get() = Icons.Outlined.AccountCircle
internal val Show: ImageVector get() = Icons.Outlined.Visibility
internal val Sidebar: ImageVector get() = Icons.Outlined.VerticalSplit
internal val SmallWindow: ImageVector get() = Icons.Outlined.Widgets
internal val Sort1: ImageVector get() = Icons.Outlined.Sort
internal val Store: ImageVector get() = Icons.Outlined.Work
internal val TakePhoto: ImageVector get() = Icons.Outlined.CameraAlt
internal val Tune: ImageVector get() = Icons.Outlined.Tune
internal val VolumeOff: ImageVector get() = Icons.Outlined.VolumeOff
internal val VolumeUp: ImageVector get() = Icons.Outlined.VolumeUp
internal val Waiting: ImageVector get() = Icons.Outlined.CloudDownload
internal val Widget: ImageVector get() = Icons.Outlined.Widgets
internal val Wlan: ImageVector get() = Icons.Outlined.Wifi
