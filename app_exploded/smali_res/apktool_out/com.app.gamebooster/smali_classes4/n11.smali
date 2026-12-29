.class public abstract Ln11;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LqK1;

.field public final b:Lv42;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LfG;

    const/16 v1, 0xf

    invoke-direct {v0, p0, v1}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Ln11;->b:Lv42;

    return-void
.end method


# virtual methods
.method public abstract a()Lq11;
.end method

.method public final b()Lhg;
    .locals 2

    iget-object v0, p0, Ln11;->a:LqK1;

    if-eqz v0, :cond_0

    iget-object v0, v0, LqK1;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lhg;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "You attempted to access the app context before the module was created. Defer accessing the context until after the module initializes."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c(Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 7

    iget-object v0, p0, Ln11;->b:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li20;

    if-eqz v0, :cond_7

    check-cast v0, LxE0;

    iget-object v0, v0, LxE0;->a:Lw11;

    iget-object v1, v0, Lw11;->b:Lq11;

    iget-object v1, v1, Lq11;->g:Lty2;

    if-eqz v1, :cond_6

    iget-object v1, v1, Lty2;->a:Ljava/lang/Object;

    check-cast v1, [Ljava/lang/String;

    if-eqz v1, :cond_6

    invoke-static {v1, p2}, Lli;->d0([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_6

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    const/4 v6, 0x2

    invoke-static {v6, v5}, LY81;->p(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    move-object v2, v1

    :cond_1
    iget-object p1, v0, Lw11;->a:Ln11;

    iget-object p1, p1, Ln11;->a:LqK1;

    if-eqz p1, :cond_5

    iget-boolean v3, v0, Lw11;->c:Z

    if-eqz v3, :cond_2

    iget-object v0, v0, Lw11;->d:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lexpo/modules/kotlin/jni/JavaScriptModuleObject;

    :cond_2
    if-nez v1, :cond_3

    goto :goto_1

    :cond_3
    :try_start_0
    invoke-virtual {p1}, LqK1;->a()Lexpo/modules/kotlin/jni/JSIContext;

    move-result-object p1

    invoke-static {v1, p1, p2, v2}, Lexpo/modules/kotlin/jni/JNIUtils;->emitEvent(Lexpo/modules/kotlin/jni/JavaScriptModuleObject;Lexpo/modules/kotlin/jni/JSIContext;Ljava/lang/String;Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {v1}, Lexpo/modules/kotlin/jni/JavaScriptModuleObject;->a()Z

    move-result p2

    if-nez p2, :cond_4

    goto :goto_1

    :cond_4
    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The module wasn\'t created! You can\'t access the runtime context."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    const-string p1, "Unsupported event: "

    const-string v0, "."

    invoke-static {p1, p2, v0}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_7
    :goto_1
    return-void
.end method
