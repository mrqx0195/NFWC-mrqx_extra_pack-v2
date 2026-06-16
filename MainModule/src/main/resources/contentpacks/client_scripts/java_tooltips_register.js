// priority: -100
var organTooltipDataMap = MrqxTooltipExporter.exportOrganTooltipData()
var itemTooltipDataMap = MrqxTooltipExporter.exportItemTooltipData()

function isCallable(obj) {
    if (obj === null || obj === undefined) return false
    if (typeof obj !== 'object') return false
    try {
        return obj instanceof Java.type('dev.latvian.mods.rhino.Callable')
    } catch (e) {
        return typeof obj.call === 'function'
    }
}

function wrapCallable(callable) {
    return function () {
        var args = Array.prototype.slice.call(arguments)
        var result = callable.call(null, null, null, args)
        if (result !== null && result !== undefined && result.length !== undefined) {
            return result
        }
        return result ? [result] : []
    }
}

var entrySet = organTooltipDataMap.entrySet()
var iter = entrySet.iterator()
while (iter.hasNext()) {
    var entry = iter.next()
    var itemId = entry.getKey()
    var data = entry.getValue()

    var tooltip = new _MultiStateTooltip(itemId)

    var defaultList = data.get('default')
    for (var i = 0; i < defaultList.size(); i++) {
        var item = defaultList.get(i)
        if (isCallable(item)) {
            tooltip.addDefault(wrapCallable(item))
        } else {
            tooltip.addDefault(item)
        }
    }

    var ctrlList = data.get('ctrl')
    for (var i = 0; i < ctrlList.size(); i++) {
        var item = ctrlList.get(i)
        if (isCallable(item)) {
            tooltip.addCtrl(wrapCallable(item))
        } else {
            tooltip.addCtrl(item)
        }
    }

    var shiftList = data.get('shift')
    for (var i = 0; i < shiftList.size(); i++) {
        var item = shiftList.get(i)
        if (isCallable(item)) {
            tooltip.addShift(wrapCallable(item))
        } else {
            tooltip.addShift(item)
        }
    }

    var altList = data.get('alt')
    for (var i = 0; i < altList.size(); i++) {
        var item = altList.get(i)
        if (isCallable(item)) {
            tooltip.addAlt(wrapCallable(item))
        } else {
            tooltip.addAlt(item)
        }
    }

    tooltip.setShiftDescription(data.get('shiftDesc'))
    tooltip.setShiftHoldingDescription(data.get('shiftHoldingDesc'))
    tooltip.setCtrlDescription(data.get('ctrlDesc'))
    tooltip.setCtrlHoldingDescription(data.get('ctrlHoldingDesc'))
    tooltip.setAltDescription(data.get('altDesc'))
    tooltip.setAltHoldingDescription(data.get('altHoldingDesc'))

    _RegistryOrganTooltip(tooltip)
}

console.log('[mrqxExtraPack Tooltip] Registered ' + organTooltipDataMap.size() + ' organ tooltips from Java data')


function addLines(tooltip, listName, methodName) {
    var list = itemTooltipDataMap.get(tooltip.itemId).get(listName)
    if (list && typeof list.size === 'function') {
        for (var i = 0; i < list.size(); i++) {
            var item = list.get(i)
            if (item == null) continue
            if (isCallable(item)) {
                tooltip[methodName](wrapCallable(item))
            } else {
                tooltip[methodName](item)
            }
        }
    }
}

var itemEntrySet = itemTooltipDataMap.entrySet()
var itemIter = itemEntrySet.iterator()
while (itemIter.hasNext()) {
    var entry = itemIter.next()
    var itemId = entry.getKey()
    var data = entry.getValue()

    var tooltip = new _MultiStateTooltip(itemId)

    addLines(tooltip, 'default', 'addDefault')
    addLines(tooltip, 'ctrl', 'addCtrl')
    addLines(tooltip, 'shift', 'addShift')
    addLines(tooltip, 'alt', 'addAlt')

    var desc
    if ((desc = data.get('shiftDesc')) != null) tooltip.setShiftDescription(desc)
    if ((desc = data.get('shiftHoldingDesc')) != null) tooltip.setShiftHoldingDescription(desc)
    if ((desc = data.get('ctrlDesc')) != null) tooltip.setCtrlDescription(desc)
    if ((desc = data.get('ctrlHoldingDesc')) != null) tooltip.setCtrlHoldingDescription(desc)
    if ((desc = data.get('altDesc')) != null) tooltip.setAltDescription(desc)
    if ((desc = data.get('altHoldingDesc')) != null) tooltip.setAltHoldingDescription(desc)

    _ApplyMultiStateTooltip(tooltip)
}

console.log('[mrqxExtraPack Tooltip] Applied ' + itemTooltipDataMap.size() + ' item tooltips from Java data')