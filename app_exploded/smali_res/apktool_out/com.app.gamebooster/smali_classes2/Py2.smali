.class public final LPy2;
.super Llx2;


# instance fields
.field public final c:Ljava/util/HashSet;

.field public final d:Lorg/json/JSONObject;

.field public final e:J

.field public final synthetic f:I


# direct methods
.method public constructor <init>(LhJ1;Ljava/util/HashSet;Lorg/json/JSONObject;JI)V
    .locals 0

    iput p6, p0, LPy2;->f:I

    invoke-direct {p0, p1}, Llx2;-><init>(LhJ1;)V

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, LPy2;->c:Ljava/util/HashSet;

    iput-object p3, p0, LPy2;->d:Lorg/json/JSONObject;

    iput-wide p4, p0, LPy2;->e:J

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 6

    iget v0, p0, LPy2;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, LVx2;->c:LVx2;

    if-eqz v0, :cond_1

    iget-object v0, v0, LVx2;->a:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWw2;

    iget-object v2, p0, LPy2;->c:Ljava/util/HashSet;

    iget-object v3, v1, LWw2;->h:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, LWw2;->e:LI5;

    iget-wide v2, p0, LPy2;->e:J

    iget-wide v4, v1, LI5;->d:J

    cmp-long v2, v2, v4

    if-ltz v2, :cond_0

    const/4 v2, 0x2

    iput v2, v1, LI5;->c:I

    sget-object v2, LwN;->n:LwN;

    invoke-virtual {v1}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v3

    iget-object v1, v1, LI5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    filled-new-array {p1, v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v4, "setNativeViewHierarchy"

    invoke-virtual {v2, v3, v4, v1}, LwN;->j(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-super {p0, p1}, Llx2;->a(Ljava/lang/String;)V

    return-void

    :pswitch_0
    sget-object v0, LVx2;->c:LVx2;

    if-eqz v0, :cond_3

    iget-object v0, v0, LVx2;->a:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWw2;

    iget-object v2, p0, LPy2;->c:Ljava/util/HashSet;

    iget-object v3, v1, LWw2;->h:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v1, v1, LWw2;->e:LI5;

    iget-wide v2, p0, LPy2;->e:J

    iget-wide v4, v1, LI5;->d:J

    cmp-long v2, v2, v4

    if-ltz v2, :cond_2

    iget v2, v1, LI5;->c:I

    const/4 v3, 0x3

    if-eq v2, v3, :cond_2

    iput v3, v1, LI5;->c:I

    sget-object v2, LwN;->n:LwN;

    invoke-virtual {v1}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v3

    iget-object v1, v1, LI5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    filled-new-array {p1, v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v4, "setNativeViewHierarchy"

    invoke-virtual {v2, v3, v4, v1}, LwN;->j(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-super {p0, p1}, Llx2;->a(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget p1, p0, LPy2;->f:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, Llx2;->b:LhJ1;

    iget-object v0, p1, LhJ1;->a:Ljava/lang/Object;

    check-cast v0, Lorg/json/JSONObject;

    iget-object v1, p0, LPy2;->d:Lorg/json/JSONObject;

    invoke-static {v1, v0}, LWx2;->e(Lorg/json/JSONObject;Lorg/json/JSONObject;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iput-object v1, p1, LhJ1;->a:Ljava/lang/Object;

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_0
    iget-object p1, p0, LPy2;->d:Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, LPy2;->f:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, LPy2;->a(Ljava/lang/String;)V

    return-void

    :pswitch_0
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, LPy2;->a(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
