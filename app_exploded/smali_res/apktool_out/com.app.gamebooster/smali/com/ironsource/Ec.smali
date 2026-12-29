.class public final Lcom/ironsource/Ec;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Ec$a;
    }
.end annotation


# static fields
.field public static final e:Lcom/ironsource/Ec$a;

.field private static volatile f:Lcom/ironsource/Ec;


# instance fields
.field private a:Lcom/ironsource/de;

.field private final b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private c:Ljava/lang/String;

.field private d:Lcom/ironsource/d4;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/Ec$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/Ec$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/Ec;->e:Lcom/ironsource/Ec$a;

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/ironsource/Ec;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/ironsource/Ec;->c:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ironsource/Ec;-><init>()V

    return-void
.end method

.method public static final synthetic a()Lcom/ironsource/Ec;
    .locals 1

    .line 1
    sget-object v0, Lcom/ironsource/Ec;->f:Lcom/ironsource/Ec;

    return-object v0
.end method

.method public static final synthetic a(Lcom/ironsource/Ec;)V
    .locals 0

    .line 2
    sput-object p0, Lcom/ironsource/Ec;->f:Lcom/ironsource/Ec;

    return-void
.end method

.method public static final d()Lcom/ironsource/Ec;
    .locals 1

    sget-object v0, Lcom/ironsource/Ec;->e:Lcom/ironsource/Ec$a;

    invoke-virtual {v0}, Lcom/ironsource/Ec$a;->a()Lcom/ironsource/Ec;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final a(Lcom/ironsource/d4;)V
    .locals 0

    .line 5
    iput-object p1, p0, Lcom/ironsource/Ec;->d:Lcom/ironsource/d4;

    return-void
.end method

.method public final a(Lcom/ironsource/de;)V
    .locals 0

    .line 3
    iput-object p1, p0, Lcom/ironsource/Ec;->a:Lcom/ironsource/de;

    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iput-object p1, p0, Lcom/ironsource/Ec;->c:Ljava/lang/String;

    return-void
.end method

.method public final b()Lcom/ironsource/d4;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Ec;->d:Lcom/ironsource/d4;

    return-object v0
.end method

.method public final c()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Ec;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object v0
.end method

.method public final e()Lcom/ironsource/de;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Ec;->a:Lcom/ironsource/de;

    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Ec;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final g()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Ec;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void
.end method
