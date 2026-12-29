.class public final synthetic Lkr;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final b:Lkr;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lkr;

    const-string v4, "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;"

    const/4 v5, 0x1

    const/4 v1, 0x2

    const-class v2, Llr;

    const-string v3, "createSegment"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, Lkr;->b:Lkr;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    move-object v3, p2

    check-cast v3, LOv;

    sget-object p1, Llr;->a:LOv;

    new-instance v0, LOv;

    iget-object v4, v3, LOv;->e:Ljr;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, LOv;-><init>(JLOv;Ljr;I)V

    return-object v0
.end method
