.class public final LQY1;
.super Lpf2;
.source "SourceFile"


# static fields
.field public static final b:LPY1;


# instance fields
.field public final a:Lpf2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LPY1;

    invoke-direct {v0}, LPY1;-><init>()V

    sput-object v0, LQY1;->b:LPY1;

    return-void
.end method

.method public constructor <init>(Lpf2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQY1;->a:Lpf2;

    return-void
.end method


# virtual methods
.method public final read(LpC0;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LQY1;->a:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Date;

    if-eqz p1, :cond_0

    new-instance v0, Ljava/sql/Timestamp;

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ljava/sql/Timestamp;-><init>(J)V

    return-object v0

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final write(LHC0;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Ljava/sql/Timestamp;

    iget-object v0, p0, LQY1;->a:Lpf2;

    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method
