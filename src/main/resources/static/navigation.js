(() => {
 const header=document.querySelector('.nav, .pt-nav, .tv-nav');
 if(!header)return;

 const features=[['Home','/'],['Match Clock','/match-clock.html'],['RumbleGame','/rumble.html'],['Killers','/killers.html'],['Tournament Brackets','/tournaments.html'],['Live tournaments','/live.html']];
 const themeKeys=['pooltimes.theme','royalrumble.theme'];
 let darkTheme=document.documentElement.classList.contains('theme-dark');
 try{
  const saved=themeKeys.map(key=>localStorage.getItem(key)).find(value=>value!==null);
  if(saved!==undefined)darkTheme=saved==='dark';
  document.documentElement.classList.toggle('theme-dark',darkTheme);
 }catch{}

 function normalizeDesktopNavigation(){
  let nav=header.querySelector('nav');
  if(!nav){
   nav=document.createElement('nav');nav.className='pt-global-nav';nav.setAttribute('aria-label','PoolTimes features');
   const brand=header.querySelector('.logo, .pt-brand');
   if(brand)brand.after(nav);else header.prepend(nav);
  }
  nav.classList.add('pt-global-nav');nav.setAttribute('aria-label','Main navigation');nav.replaceChildren();
  for(const [name,href] of features){const link=document.createElement('a');link.href=href;link.dataset.featureLink=name;link.textContent=name;nav.append(link)}
 }

 function makeThemeSwitch(parent){
  const button=document.createElement('button');button.type='button';button.className='theme-switch';
  button.addEventListener('click',()=>{
   darkTheme=!darkTheme;
   document.documentElement.classList.toggle('theme-dark',darkTheme);
   try{themeKeys.forEach(key=>localStorage.setItem(key,darkTheme?'dark':'light'))}catch{}
   syncThemeSwitches();
  });
  parent.append(button);return button;
 }

 function syncThemeSwitches(){
  for(const button of switches){
   button.setAttribute('aria-pressed',String(darkTheme));
   button.setAttribute('aria-label',`Switch to ${darkTheme?'light':'dark'} theme`);
   button.innerHTML=`<span class="theme-switch-copy">${darkTheme?'Dark':'Light'} theme</span><span class="theme-switch-track"><i></i></span>`;
  }
 }

 normalizeDesktopNavigation();
 const switches=[];
 const desktopSwitchWrap=document.createElement('span');desktopSwitchWrap.className='theme-switch-wrap desktop-theme-switch';
 header.append(desktopSwitchWrap);switches.push(makeThemeSwitch(desktopSwitchWrap));

 const trigger=document.createElement('button');trigger.type='button';trigger.className='site-menu-trigger';
 trigger.setAttribute('aria-label','Open navigation');trigger.setAttribute('aria-haspopup','dialog');
 trigger.innerHTML='<span></span><span></span><span></span>';header.append(trigger);

 const dialog=document.createElement('dialog');dialog.className='site-mobile-menu';dialog.setAttribute('aria-label','PoolTimes navigation');
 dialog.innerHTML=`
  <div class="site-menu-shell">
   <div class="site-menu-top"><a class="site-menu-brand" href="/"><span class="site-menu-mark">P</span><span>pool<span>times</span></span></a><button class="site-menu-close" type="button" aria-label="Close navigation">×</button></div>
   <div class="site-menu-content"><span class="site-menu-eyebrow">EXPLORE POOLTIMES</span><nav aria-label="Main navigation">
    <a href="/"><span>Home<small>All games and matches</small></span><b>↗</b></a>
    <a href="/match-clock.html"><span>Match Clock<small>Live match timers</small></span><b>↗</b></a>
    <a href="/rumble.html"><span>RumbleGame<small>Winner stays tournaments</small></span><b>↗</b></a>
    <a href="/killers.html"><span>Killers<small>Last life standing</small></span><b>↗</b></a>
    <a href="/tournaments.html"><span>Tournament Brackets<small>Groups and knockout draws</small></span><b>↗</b></a>
    <a href="/live.html"><span>Live tournaments<small>Follow games in progress</small></span><b>↗</b></a>
   </nav><a class="site-menu-host" href="/tournaments.html">Build a tournament <span>↗</span></a></div>
   <div class="site-menu-bottom"><span>APPEARANCE</span><div class="site-menu-theme"></div></div>
  </div>`;
 document.body.append(dialog);
 const menuTheme=dialog.querySelector('.site-menu-theme');switches.push(makeThemeSwitch(menuTheme));syncThemeSwitches();

 const closeButton=dialog.querySelector('.site-menu-close');
 const closeMenu=()=>{if(dialog.open)dialog.close();trigger.setAttribute('aria-expanded','false');trigger.setAttribute('aria-label','Open navigation')};
 trigger.addEventListener('click',()=>{dialog.showModal();trigger.setAttribute('aria-expanded','true');trigger.setAttribute('aria-label','Close navigation');closeButton.focus()});
 closeButton.addEventListener('click',closeMenu);
 dialog.addEventListener('click',event=>{if(event.target===dialog)closeMenu()});
 dialog.querySelectorAll('a').forEach(link=>link.addEventListener('click',closeMenu));
 dialog.addEventListener('close',()=>{trigger.setAttribute('aria-expanded','false');trigger.setAttribute('aria-label','Open navigation')});
})();
