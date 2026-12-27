const assert=require('node:assert/strict'),fs=require('fs'),vm=require('vm')
const els={},select=id=>els[id]??={value:'',style:{},focus(){},setSelectionRange(){},close(){},showModal(){}}
const env={document:{getElementById:select},window:{AndroidCopy:{copyPrice:x=>env.price=x}},localStorage:{},setTimeout(){},clearTimeout(){}}
vm.createContext(env)
vm.runInContext(fs.readFileSync('app/src/main/assets/TorobPay.html','utf8').split('<script>')[1].split('</script>')[0],env)
function enter(s){select('amount').value=s;select('amount').selectionStart=s.length;select('amount').oninput()}
function read(id){return select(id).textContent}
assert(select('copy').disabled)
enter('٥٢٨٤٥٠٠')
assert.deepEqual(['sale','fee','tax','ded','net'].map(read),['۶٬۵۰۰٬۰۰۰','۱٬۱۰۵٬۰۰۰','۱۱۰٬۵۰۰','۱٬۲۱۵٬۵۰۰','۵٬۲۸۴٬۵۰۰'])
enter('۶٬۵۰۰٬۰۰۰');select('copy').onclick();assert.equal(env.price,'7995080')
select('edit').onclick();select('f').value='۹۹';select('f').oninput();assert(select('save').disabled)
select('f').value='۰';select('save').onclick();assert.equal(read('sale'),'۶٬۵۰۰٬۰۰۰')
assert.equal(env.localStorage.rates,'[0,1000]')
select('clear').onclick();assert(select('copy').disabled)
for(let i=1n;i<=5000n;i++)for(let pair of [[1700,1000],[0,0],[1855,925],[9999,0]]){
const a=env.calculate(i,...pair);assert(a.net>=i&&a.fee+a.tax+a.net===a.sale)}
console.log('20000 cases and UI logic OK')
