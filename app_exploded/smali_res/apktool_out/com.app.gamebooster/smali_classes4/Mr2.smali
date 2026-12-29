.class public abstract LMr2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Z

.field public static final b:Ljava/util/WeakHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "*"

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    const-string v0, ""

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    const/4 v0, 0x1

    sput-boolean v0, LMr2;->a:Z

    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    sput-object v0, LMr2;->b:Ljava/util/WeakHashMap;

    return-void
.end method

.method public static a(Landroid/webkit/WebView;Ljava/lang/String;Ljava/util/Set;LLr2;)V
    .locals 2

    sget-object v0, LRr2;->h:LEe;

    invoke-virtual {v0}, LFe;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LMr2;->b(Landroid/webkit/WebView;)Lks2;

    move-result-object p0

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    invoke-interface {p2, v0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    iget-object p0, p0, Lks2;->a:Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;

    new-instance v0, Lsr2;

    const/4 v1, 0x0

    invoke-direct {v0, p3, v1}, Lsr2;-><init>(Ljava/lang/Object;I)V

    new-instance p3, LWp;

    invoke-direct {p3, v0}, LWp;-><init>(Lsr2;)V

    invoke-interface {p0, p1, p2, p3}, Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;->addWebMessageListener(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/reflect/InvocationHandler;)V

    return-void

    :cond_0
    invoke-static {}, LRr2;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method

.method public static b(Landroid/webkit/WebView;)Lks2;
    .locals 3

    sget-object v0, LRr2;->m:LEe;

    invoke-virtual {v0}, LFe;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-boolean v0, LMr2;->a:Z

    if-eqz v0, :cond_1

    sget-object v0, LMr2;->b:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lks2;

    if-nez v1, :cond_0

    new-instance v1, Lks2;

    sget-object v2, LTr2;->a:Lls2;

    invoke-interface {v2, p0}, Lls2;->createWebView(Landroid/webkit/WebView;)Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;

    move-result-object v2

    invoke-direct {v1, v2}, Lks2;-><init>(Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;)V

    invoke-virtual {v0, p0, v1}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-object v1

    :cond_1
    new-instance v0, Lks2;

    sget-object v1, LTr2;->a:Lls2;

    invoke-interface {v1, p0}, Lls2;->createWebView(Landroid/webkit/WebView;)Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;

    move-result-object p0

    invoke-direct {v0, p0}, Lks2;-><init>(Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;)V

    return-object v0
.end method

.method public static c()Ljava/lang/String;
    .locals 1

    sget-object v0, LRr2;->j:LEe;

    invoke-virtual {v0}, LFe;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, LTr2;->a:Lls2;

    invoke-interface {v0}, Lls2;->getStatics()Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;

    move-result-object v0

    invoke-interface {v0}, Lorg/chromium/support_lib_boundary/StaticsBoundaryInterface;->getVariationsHeader()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-static {}, LRr2;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object v0

    throw v0
.end method

.method public static d(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 1

    sget-object v0, LRr2;->h:LEe;

    invoke-virtual {v0}, LFe;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LMr2;->b(Landroid/webkit/WebView;)Lks2;

    move-result-object p0

    iget-object p0, p0, Lks2;->a:Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;

    invoke-interface {p0, p1}, Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;->removeWebMessageListener(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {}, LRr2;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method
