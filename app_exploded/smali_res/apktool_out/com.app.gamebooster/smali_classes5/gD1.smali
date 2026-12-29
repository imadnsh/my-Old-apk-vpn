.class public final LgD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnI0;


# static fields
.field public static final i:Z

.field public static final j:Ljava/util/HashMap;


# instance fields
.field public a:[I

.field public b:Ljava/lang/String;

.field public c:I

.field public d:[Ljava/lang/String;

.field public e:[Ljava/lang/String;

.field public f:[Ljava/lang/String;

.field public g:LiI0;

.field public h:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    :try_start_0
    const-string v0, "true"

    const-string v1, "kotlin.ignore.old.metadata"

    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    sput-boolean v0, LgD1;->i:Z
    :try_end_0
    .catch Ljava/security/AccessControlException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    sput-boolean v0, LgD1;->i:Z

    :goto_0
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LgD1;->j:Ljava/util/HashMap;

    new-instance v1, LRc0;

    const-string v2, "kotlin.jvm.internal.KotlinClass"

    invoke-direct {v1, v2}, LRc0;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    sget-object v2, LiI0;->e:LiI0;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LRc0;

    const-string v2, "kotlin.jvm.internal.KotlinFileFacade"

    invoke-direct {v1, v2}, LRc0;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    sget-object v2, LiI0;->f:LiI0;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LRc0;

    const-string v2, "kotlin.jvm.internal.KotlinMultifileClass"

    invoke-direct {v1, v2}, LRc0;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    sget-object v2, LiI0;->h:LiI0;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LRc0;

    const-string v2, "kotlin.jvm.internal.KotlinMultifileClassPart"

    invoke-direct {v1, v2}, LRc0;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    sget-object v2, LiI0;->i:LiI0;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LRc0;

    const-string v2, "kotlin.jvm.internal.KotlinSyntheticClass"

    invoke-direct {v1, v2}, LRc0;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, Lfk0;->t0(LRc0;)Lkx;

    move-result-object v1

    sget-object v2, LiI0;->g:LiI0;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final L(Lkx;LbF1;)LlI0;
    .locals 1

    invoke-virtual {p1}, Lkx;->a()LRc0;

    move-result-object p2

    sget-object v0, LKC0;->a:LRc0;

    invoke-virtual {p2, v0}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p1, LQ71;

    invoke-direct {p1, p0}, LQ71;-><init>(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    sget-object v0, LKC0;->o:LRc0;

    invoke-virtual {p2, v0}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    new-instance p1, LxZ1;

    const/16 p2, 0x1a

    invoke-direct {p1, p0, p2}, LxZ1;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :cond_1
    sget-boolean p2, LgD1;->i:Z

    if-eqz p2, :cond_2

    goto :goto_0

    :cond_2
    iget-object p2, p0, LgD1;->g:LiI0;

    if-eqz p2, :cond_3

    goto :goto_0

    :cond_3
    sget-object p2, LgD1;->j:Ljava/util/HashMap;

    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LiI0;

    if-eqz p1, :cond_4

    iput-object p1, p0, LgD1;->g:LiI0;

    new-instance p1, Lsr2;

    const/16 p2, 0x1a

    invoke-direct {p1, p0, p2}, Lsr2;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :cond_4
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method
