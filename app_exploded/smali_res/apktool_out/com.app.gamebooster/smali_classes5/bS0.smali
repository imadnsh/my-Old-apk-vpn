.class public final LbS0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lln0;


# direct methods
.method public constructor <init>(Lln0;)V
    .locals 1

    const-string v0, "platformProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LbS0;->a:Lln0;

    return-void
.end method


# virtual methods
.method public final a(LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, LaS0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LaS0;

    iget v1, v0, LaS0;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LaS0;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, LaS0;

    invoke-direct {v0, p0, p1}, LaS0;-><init>(LbS0;LyF;)V

    :goto_0
    iget-object p1, v0, LaS0;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LaS0;->l:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v1, v0, LaS0;->i:Ljava/lang/String;

    iget-object v2, v0, LaS0;->h:[Lkotlin/Pair;

    iget-object v4, v0, LaS0;->g:[Lkotlin/Pair;

    iget-object v0, v0, LaS0;->f:LbS0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const/16 p1, 0xb

    new-array v2, p1, [Lkotlin/Pair;

    iput-object p0, v0, LaS0;->f:LbS0;

    iput-object v2, v0, LaS0;->g:[Lkotlin/Pair;

    iput-object v2, v0, LaS0;->h:[Lkotlin/Pair;

    const-string p1, "ossdk.install_id"

    iput-object p1, v0, LaS0;->i:Ljava/lang/String;

    iput v3, v0, LaS0;->l:I

    iget-object v0, p0, LbS0;->a:Lln0;

    check-cast v0, LKS0;

    iget-object v0, v0, LKS0;->f:LCS0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-virtual {v0}, LCS0;->a()Landroid/content/SharedPreferences;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v4, "InstallId-Null"

    if-eqz v0, :cond_3

    :try_start_1
    const-string v5, "PREFS_OS_INSTALL_ID"

    invoke-interface {v0, v5, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    if-nez v0, :cond_4

    move-object v0, v4

    goto :goto_2

    :catch_0
    const-string v0, "InstallId-NotFound"

    :cond_4
    :goto_2
    if-ne v0, v1, :cond_5

    return-object v1

    :cond_5
    move-object v1, p1

    move-object p1, v0

    move-object v4, v2

    move-object v0, p0

    :goto_3
    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x0

    aput-object v5, v2, p1

    iget-object v0, v0, LbS0;->a:Lln0;

    move-object v1, v0

    check-cast v1, LKS0;

    iget-object v2, v1, LKS0;->g:Ljava/lang/String;

    new-instance v5, Lkotlin/Pair;

    const-string v6, "ossdk.sdk_base"

    invoke-direct {v5, v6, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v5, v4, v3

    iget-object v2, v1, LKS0;->h:Ljava/lang/String;

    new-instance v3, Lkotlin/Pair;

    const-string v5, "ossdk.sdk_base_version"

    invoke-direct {v3, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v2, 0x2

    aput-object v3, v4, v2

    new-instance v2, Lkotlin/Pair;

    const-string v3, "ossdk.kmp_version"

    const-string v5, "v0.5.0"

    invoke-direct {v2, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v3, 0x3

    aput-object v2, v4, v3

    iget-object v2, v1, LKS0;->b:Ljava/lang/String;

    new-instance v3, Lkotlin/Pair;

    const-string v5, "ossdk.app_package_id"

    invoke-direct {v3, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v2, 0x4

    aput-object v3, v4, v2

    iget-object v2, v1, LKS0;->c:Ljava/lang/String;

    new-instance v3, Lkotlin/Pair;

    const-string v5, "ossdk.app_version"

    invoke-direct {v3, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v2, 0x5

    aput-object v3, v4, v2

    iget-object v2, v1, LKS0;->i:Ljava/lang/String;

    new-instance v3, Lkotlin/Pair;

    const-string v5, "device.manufacturer"

    invoke-direct {v3, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v2, 0x6

    aput-object v3, v4, v2

    iget-object v3, v1, LKS0;->j:Ljava/lang/String;

    new-instance v5, Lkotlin/Pair;

    const-string v6, "device.model.identifier"

    invoke-direct {v5, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v3, 0x7

    aput-object v5, v4, v3

    iget-object v3, v1, LKS0;->k:Ljava/lang/String;

    new-instance v5, Lkotlin/Pair;

    const-string v6, "os.name"

    invoke-direct {v5, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v3, 0x8

    aput-object v5, v4, v3

    iget-object v3, v1, LKS0;->l:Ljava/lang/String;

    new-instance v5, Lkotlin/Pair;

    const-string v6, "os.version"

    invoke-direct {v5, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v3, 0x9

    aput-object v5, v4, v3

    iget-object v1, v1, LKS0;->m:Ljava/lang/String;

    new-instance v3, Lkotlin/Pair;

    const-string v5, "os.build_id"

    invoke-direct {v3, v5, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v1, 0xa

    aput-object v3, v4, v1

    invoke-static {v4}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v1

    check-cast v0, LKS0;

    iget-object v3, v0, LKS0;->n:Ljava/lang/String;

    const-string v4, "ossdk.sdk_wrapper"

    invoke-static {v1, v4, v3}, LYR0;->a(Ljava/util/LinkedHashMap;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "ossdk.sdk_wrapper_version"

    iget-object v4, v0, LKS0;->o:Ljava/lang/String;

    invoke-static {v1, v3, v4}, LYR0;->a(Ljava/util/LinkedHashMap;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, v0, LKS0;->p:Ljava/lang/String;

    if-eqz v3, :cond_7

    invoke-static {v3}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_4

    :cond_6
    const-string v4, "ossdk.kotlin_version"

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    :goto_4
    iget-object v0, v0, LKS0;->q:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_8
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v5, "key"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_6
    const-string v5, "ossdk."

    invoke-static {v4, v5, p1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-virtual {v4, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    const-string v5, "substring(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_6

    :cond_9
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_a

    goto :goto_5

    :cond_a
    sget-object v6, LYR0;->a:Ljava/util/Set;

    invoke-interface {v6, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_8

    if-eqz v3, :cond_8

    invoke-static {v3}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_b

    goto :goto_5

    :cond_b
    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_c
    invoke-static {v1}, LfW0;->u0(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method
