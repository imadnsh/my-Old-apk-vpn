.class public final synthetic LbQ1;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final b:LbQ1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LbQ1;

    const-string v4, "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;"

    const/4 v5, 0x1

    const/4 v1, 0x2

    const-class v2, LfQ1;

    const-string v3, "createSegment"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LbQ1;->b:LbQ1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    check-cast p2, LgQ1;

    sget p1, LfQ1;->a:I

    new-instance p1, LgQ1;

    const/4 v2, 0x0

    invoke-direct {p1, v0, v1, p2, v2}, LgQ1;-><init>(JLgQ1;I)V

    return-object p1
.end method
