.class public LJw2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "protocol"
    .end annotation
.end field

.field private b:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "duration"
    .end annotation
.end field

.field private c:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "rate"
    .end annotation
.end field

.field private d:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "timeout"
    .end annotation
.end field

.field private e:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "payload_size"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LJw2;->b:Ljava/lang/Integer;

    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LJw2;->a:Ljava/lang/String;

    return-void
.end method

.method public final c(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LJw2;->c:Ljava/lang/Integer;

    return-void
.end method

.method public final d(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LJw2;->d:Ljava/lang/Integer;

    return-void
.end method

.method public final e(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, LJw2;->e:Ljava/lang/Integer;

    return-void
.end method
