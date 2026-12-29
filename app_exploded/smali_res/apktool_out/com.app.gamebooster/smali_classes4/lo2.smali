.class public abstract Llo2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Lfo2;

.field public static final f:Lfo2;

.field public static final g:Lfo2;

.field public static final h:Lfo2;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/reflect/Method;

.field public final d:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Lmo2;->a:Ljava/util/HashMap;

    new-instance v0, Lfo2;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lfo2;-><init>(I)V

    sput-object v0, Llo2;->e:Lfo2;

    new-instance v0, Lfo2;

    const/4 v2, 0x3

    invoke-direct {v0, v2}, Lfo2;-><init>(I)V

    sput-object v0, Llo2;->f:Lfo2;

    new-instance v0, Lfo2;

    const/4 v2, 0x1

    invoke-direct {v0, v2}, Lfo2;-><init>(I)V

    sput-object v0, Llo2;->g:Lfo2;

    new-instance v0, Lfo2;

    invoke-direct {v0, v1}, Lfo2;-><init>(I)V

    sput-object v0, Llo2;->h:Lfo2;

    return-void
.end method

.method public constructor <init>(LwB1;Ljava/lang/String;Ljava/lang/reflect/Method;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-interface {p1}, LwB1;->name()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Llo2;->a:Ljava/lang/String;

    .line 3
    const-string v0, "__default_type__"

    invoke-interface {p1}, LwB1;->customType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, LwB1;->customType()Ljava/lang/String;

    move-result-object p2

    :goto_0
    iput-object p2, p0, Llo2;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Llo2;->c:Ljava/lang/reflect/Method;

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Llo2;->d:Ljava/lang/Integer;

    return-void
.end method

.method public constructor <init>(LxB1;Ljava/lang/String;Ljava/lang/reflect/Method;I)V
    .locals 2

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    invoke-interface {p1}, LxB1;->names()[Ljava/lang/String;

    move-result-object v0

    aget-object v0, v0, p4

    iput-object v0, p0, Llo2;->a:Ljava/lang/String;

    .line 8
    const-string v0, "__default_type__"

    invoke-interface {p1}, LxB1;->customType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    invoke-interface {p1}, LxB1;->customType()Ljava/lang/String;

    move-result-object p2

    :goto_0
    iput-object p2, p0, Llo2;->b:Ljava/lang/String;

    .line 10
    iput-object p3, p0, Llo2;->c:Ljava/lang/reflect/Method;

    .line 11
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Llo2;->d:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public abstract a(Landroid/content/Context;Ljava/lang/Object;)Ljava/lang/Object;
.end method
