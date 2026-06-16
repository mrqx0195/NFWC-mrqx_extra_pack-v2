// priority: -1000

if (typeof invoker === 'undefined') {
    var invoker = MrqxJsFunctionInvoker.INSTANCE
    this.invoker = invoker
    console.debug('[mrqxExtraPack Register] Created new JsFunctionInvoker and bound to global "invoker"')
}

if (typeof objectRegistry === 'undefined') {
    var objectRegistry = MrqxScriptableRegistry.INSTANCE
    this.objectRegistry = objectRegistry
    console.debug('[mrqxExtraPack Register] Created new ScriptableRegistry and bound to global "objectRegistry"')
}

function registerAllGlobalFunctions() {
    var global = this
    var count = 0
    for (var name in global) {
        var prop = global[name]
        if (typeof prop === 'function') {
            try {
                invoker.registerFunction(name, prop)
                count++
                console.debug('[mrqxExtraPack Register] Registered function: ' + name)
            } catch (e) {
                console.warn('[mrqxExtraPack Register] Failed to register ' + name + ': ' + e)
            }
        }
    }
    console.debug('[mrqxExtraPack Register] Total registered functions: ' + count)
}

function registerJSObject(name, jsObject) {
    if (!jsObject || typeof jsObject !== 'object') {
        throw new Error('registerJSObject: second argument must be an object')
    }
    objectRegistry.register(name, jsObject)
    console.debug('[mrqxExtraPack Register] Registered object: ' + name)
}

function registerGlobalObject(name) {
    registerJSObject(name, this)
}

function registerAllGlobalObjects() {
    var global = this
    var count = 0
    for (var name in global) {
        var prop = global[name]
        if (typeof prop === 'object') {
            try {
                registerJSObject(name, prop)
                count++
                console.debug('[mrqxExtraPack Register] Registered object: ' + name)
            } catch (e) {
                console.warn('[mrqxExtraPack Register] Failed to register ' + name + ': ' + e)
            }
        }
    }
    console.debug('[mrqxExtraPack Register] Total registered objects: ' + count)
}

function createPriorityFuncModel(func, priority) {
    return new _PriorityFuncModel(func, priority)
}

registerAllGlobalObjects()
registerGlobalObject("_global")
registerAllGlobalFunctions()