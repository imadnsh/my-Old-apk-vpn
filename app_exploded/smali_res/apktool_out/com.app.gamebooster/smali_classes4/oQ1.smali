.class public final LoQ1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f:LlQ1;


# instance fields
.field public final a:LSG;

.field public final b:LIU;

.field public final c:Lte0;

.field public final d:Lkotlin/jvm/functions/Function1;

.field public final e:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LlQ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LoQ1;->f:LlQ1;

    return-void
.end method

.method public constructor <init>(LSG;LIU;)V
    .locals 9

    sget-object v0, LjQ1;->b:LjQ1;

    new-instance v1, LV;

    const/4 v7, 0x0

    const/16 v8, 0xd

    const/4 v2, 0x1

    sget-object v3, LoQ1;->f:LlQ1;

    const-class v4, LlQ1;

    const-string v5, "sendToSentry"

    const-string v6, "sendToSentry(Lcom/app/gamebooster/core/jni/NativeInitReporter$Problem;)V"

    invoke-direct/range {v1 .. v8}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LoQ1;->a:LSG;

    iput-object p2, p0, LoQ1;->b:LIU;

    iput-object v0, p0, LoQ1;->c:Lte0;

    iput-object v1, p0, LoQ1;->d:Lkotlin/jvm/functions/Function1;

    const-wide/32 p1, 0x1d4c0

    iput-wide p1, p0, LoQ1;->e:J

    return-void
.end method


# virtual methods
.method public final a(LX51;)V
    .locals 4

    iget-object v0, p0, LoQ1;->b:LIU;

    check-cast v0, LSN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LJU;->a:LAP;

    new-instance v1, LnQ1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, LnQ1;-><init>(LoQ1;LX51;LyF;)V

    const/4 p1, 0x2

    iget-object v3, p0, LoQ1;->a:LSG;

    invoke-static {v3, v0, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method
