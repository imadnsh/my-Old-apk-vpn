.class public Lox2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "timeouts"
    .end annotation
.end field

.field private b:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "invalid_packets"
    .end annotation
.end field

.field private c:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "tcp_errors"
    .end annotation
.end field

.field private d:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "out_of_order"
    .end annotation
.end field

.field private e:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "udp_errors"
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

    iput-object p1, p0, Lox2;->a:Ljava/lang/Integer;

    return-void
.end method

.method public final b(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lox2;->b:Ljava/lang/Integer;

    return-void
.end method

.method public final c(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lox2;->c:Ljava/lang/Integer;

    return-void
.end method

.method public final d(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lox2;->e:Ljava/lang/Integer;

    return-void
.end method

.method public final e(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lox2;->d:Ljava/lang/Integer;

    return-void
.end method
