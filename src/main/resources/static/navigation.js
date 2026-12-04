const header=document.querySelector('.nav, .pt-nav');
const mobileMenu=document.querySelector('#mobileMenu');
const ptMenu=document.querySelector('.pt-menu-panel');
const menu=mobileMenu||ptMenu;
const toggle=document.querySelector('#navToggle');
const closeButton=document.querySelector('#navClose');
const themeKeys=['pooltimes.theme','royalrumble.theme'];
let darkTheme=document.documentElement.classList.contains('theme-dark');
try{darkTheme=themeKeys.map(key=>localStorage.getItem(key)).find(value=>value!==null)==='dark';document.documentElement.classList.toggle('theme-dark',darkTheme)}catch{}

function addFeatureNavigation(){
 if(!header)return;
 const existing=header.querySelector('nav');
 if(existing){
  if(!existing.classList.contains('pt-desktop-nav')){
   existing.classList.add('pt-global-nav');
   const links=[['PoolTimes','/'],['Match Clock','/match-clock.html'],['RumbleGame','/rumble.html']];
   for(const [label,href] of [...links].reverse()){if(!existing.querySelector(`a[data-feature-link="${label}"]`)){const a=document.createElement('a');a.href=href;a.dataset.featureLink=label;a.textContent=label;existing.prepend(a)}}
  }
 }else if(!header.querySelector('.pt-global-nav')){
  const nav=document.createElement('nav');nav.className='pt-global-nav';nav.setAttribute('aria-label','PoolTimes features');
  for(const [label,href] of [['PoolTimes','/'],['Match Clock','/match-clock.html'],['RumbleGame','/rumble.html']]){const a=document.createElement('a');a.href=href;a.textContent=label;nav.append(a)}
  const logo=header.querySelector('.logo, .pt-brand');if(logo)logo.after(nav);else header.prepend(nav);
 }
 if(mobileMenu&&!mobileMenu.querySelector('[data-feature-link="RumbleGame"]')){const a=document.createElement('a');a.href='/rumble.html';a.dataset.featureLink='RumbleGame';a.innerHTML='RumbleGame <span>↗</span>';mobileMenu.insertBefore(a,[...mobileMenu.querySelectorAll('a')].find(item=>item.textContent.includes('Open tournaments'))||mobileMenu.querySelector('.mobile-menu-create'))}
}
function makeThemeSwitch(place){
 const button=document.createElement('button');button.type='button';button.className='theme-switch';button.addEventListener('click',()=>{darkTheme=!darkTheme;document.documentElement.classList.toggle('theme-dark',darkTheme);try{themeKeys.forEach(key=>localStorage.setItem(key,darkTheme?'dark':'light'))}catch{}syncSwitches()});place.append(button);return button
}
const switches=[];
addFeatureNavigation();
if(header){
 const desktop=document.createElement('span');desktop.className='theme-switch-wrap';
 if(toggle)header.insertBefore(desktop,toggle);else header.append(desktop);
 switches.push(makeThemeSwitch(desktop));
 if(menu)switches.push(makeThemeSwitch(menu));
}
function syncSwitches(){for(const button of switches){button.setAttribute('aria-pressed',String(darkTheme));button.setAttribute('aria-label',`Switch to ${darkTheme?'light':'dark'} theme`);button.innerHTML=`<span class="theme-switch-copy">${darkTheme?'Dark':'Light'}</span><span class="theme-switch-track"><i></i></span>`}}
syncSwitches();
if(mobileMenu&&toggle){
 const setOpen=open=>{mobileMenu.classList.toggle('open',open);mobileMenu.setAttribute('aria-hidden',String(!open));toggle.setAttribute('aria-expanded',String(open));toggle.setAttribute('aria-label',open?'Close navigation':'Open navigation')};
 toggle.addEventListener('click',()=>setOpen(toggle.getAttribute('aria-expanded')!=='true'));
 closeButton?.addEventListener('click',()=>setOpen(false));mobileMenu.querySelectorAll('a').forEach(link=>link.addEventListener('click',()=>setOpen(false)));
 document.addEventListener('keydown',e=>{if(e.key==='Escape')setOpen(false)});
 document.addEventListener('click',e=>{if(!mobileMenu.contains(e.target)&&!toggle.contains(e.target))setOpen(false)});
}
