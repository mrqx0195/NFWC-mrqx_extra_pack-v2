// priority: -1001
var organDataMap = MrqxOrganRegistrar.exportOrganData()

function wrapCallable(callable) {
    return function () {
        var args = Array.prototype.slice.call(arguments)
        return callable.call(null, null, null, args)
    }
}

var entrySet = organDataMap.entrySet()
var iter = entrySet.iterator()
while (iter.hasNext()) {
    var entry = iter.next()
    var itemId = entry.getKey()
    var data = entry.getValue()

    var pseudo = data.get('pseudoOrgan')
    var organ
    if (pseudo) {
        organ = _RegistryPseudoOrgan(itemId)
    } else {
        organ = _RegistryOrgan(itemId)
    }

    var scores = data.get('scores')
    for (var i = 0; i < scores.size(); i++) {
        var score = scores.get(i)
        organ.addScore(score.get('id'), score.get('value'))
    }

    var strategies = data.get('strategies')
    var strategyModel = new _OrganStrategyModel(itemId)
    var eventKeys = strategies.keySet().iterator()
    while (eventKeys.hasNext()) {
        var eventId = eventKeys.next()
        var strat = strategies.get(eventId)

        var defaultList = strat.get('default')
        for (var j = 0; j < defaultList.size(); j++) {
            var pf = defaultList.get(j)
            var rawFunc = pf.get('func')
            var priority = pf.get('priority')
            var jsFunc = wrapCallable(rawFunc)
            strategyModel.addStrategy(eventId, jsFunc, priority)
        }

        var onlyList = strat.get('only')
        for (var j = 0; j < onlyList.size(); j++) {
            var pf = onlyList.get(j)
            var rawFunc = pf.get('func')
            var priority = pf.get('priority')
            var jsFunc = wrapCallable(rawFunc)
            strategyModel.addOnlyStrategy(eventId, jsFunc, priority)
        }
    }
    _RegistryOrganStrategy(strategyModel)
}

console.log('[Java Organ] Registered ' + organDataMap.size() + ' organs from Java data')