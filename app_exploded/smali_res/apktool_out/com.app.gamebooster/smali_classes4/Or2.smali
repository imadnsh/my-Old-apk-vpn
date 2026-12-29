.class public abstract LOr2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;Ljava/lang/String;)Ltx2;
    .locals 6

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LocationHelperFactory:createByType: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "SC_PASSIVE"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-wide/32 v1, 0xea60

    const-string v3, "LOCATION_HELPER_MAX_VALID_TIME_MS"

    const/4 v4, 0x0

    if-nez v0, :cond_1

    const-string v0, "SC_OLD_LOCATION_MANAGER"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    new-instance p1, Luy2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object v4, p1, Luy2;->e:LDh2;

    iput-object v4, p1, Luy2;->f:LNw2;

    iput-boolean v0, p1, Luy2;->i:Z

    new-instance v4, Lgy2;

    invoke-direct {v4, p1, v0}, Lgy2;-><init>(Ltx2;I)V

    iput-object v4, p1, Luy2;->j:Lgy2;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->d()I

    move-result v0

    iput v0, p1, Luy2;->b:I

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    invoke-static {v4}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4, v3, v1, v2}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v1

    iput-wide v1, p1, Luy2;->a:J

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "SCLocationHelper::MIN_ACCURACY = "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    iput-object p0, p1, Luy2;->g:Landroid/content/Context;

    invoke-virtual {p1, p0}, Luy2;->c(Landroid/content/Context;)Landroid/location/Location;

    move-result-object p0

    iput-object p0, p1, Luy2;->c:Landroid/location/Location;

    return-object p1

    :cond_0
    new-instance p1, LNy2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object v4, p1, LNy2;->e:LDh2;

    iput-object v4, p1, LNy2;->f:LNw2;

    iput-boolean v0, p1, LNy2;->h:Z

    new-instance v0, LJy2;

    invoke-direct {v0, p1}, LJy2;-><init>(LNy2;)V

    iput-object v0, p1, LNy2;->i:LJy2;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    iput-object p0, p1, LNy2;->g:Landroid/content/Context;

    const/16 p0, 0xc8

    iput p0, p1, LNy2;->b:I

    const-wide/16 v0, 0x7530

    iput-wide v0, p1, LNy2;->a:J

    return-object p1

    :cond_1
    new-instance p1, Ljz2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object v4, p1, Ljz2;->f:Landroid/location/LocationManager;

    iput-object v4, p1, Ljz2;->g:LNw2;

    const-wide/16 v4, 0x0

    iput-wide v4, p1, Ljz2;->h:J

    new-instance v0, Lgy2;

    const/4 v4, 0x1

    invoke-direct {v0, p1, v4}, Lgy2;-><init>(Ltx2;I)V

    iput-object v0, p1, Ljz2;->i:Lgy2;

    new-instance v0, LVy2;

    invoke-direct {v0, p1}, LVy2;-><init>(Ljz2;)V

    iput-object v0, p1, Ljz2;->j:LVy2;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iput-object v0, p1, Ljz2;->c:Landroid/content/Context;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->d()I

    move-result v0

    iput v0, p1, Ljz2;->b:I

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    invoke-virtual {p0, v3, v1, v2}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v0

    iput-wide v0, p1, Ljz2;->a:J

    return-object p1
.end method

.method public static b(Ljava/lang/String;)Z
    .locals 4

    sget-object v0, LRr2;->a:LEe;

    sget-object v0, LFe;->c:Ljava/util/HashSet;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LgD;

    move-object v3, v2

    check-cast v3, LFe;

    iget-object v3, v3, LFe;->a:Ljava/lang/String;

    invoke-virtual {v3, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LgD;

    check-cast v0, LFe;

    invoke-virtual {v0}, LFe;->a()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {v0}, LFe;->b()Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_3
    const/4 p0, 0x1

    return p0

    :cond_4
    const/4 p0, 0x0

    return p0

    :cond_5
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Unknown feature "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
