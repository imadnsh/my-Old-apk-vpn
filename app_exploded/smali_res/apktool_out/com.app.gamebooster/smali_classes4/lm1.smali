.class public final Llm1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final j:Llm1;

.field public static final k:Llm1;

.field public static final l:Llm1;

.field public static final m:Llm1;

.field public static final n:Llm1;

.field public static final o:Llm1;

.field public static final p:Llm1;

.field public static final q:Llm1;

.field public static final r:Llm1;

.field public static final s:Llm1;


# instance fields
.field public final synthetic i:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Llm1;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->j:Llm1;

    new-instance v0, Llm1;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->k:Llm1;

    new-instance v0, Llm1;

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->l:Llm1;

    new-instance v0, Llm1;

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->m:Llm1;

    new-instance v0, Llm1;

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->n:Llm1;

    new-instance v0, Llm1;

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->o:Llm1;

    new-instance v0, Llm1;

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->p:Llm1;

    new-instance v0, Llm1;

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->q:Llm1;

    new-instance v0, Llm1;

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->r:Llm1;

    new-instance v0, Llm1;

    const/16 v2, 0x9

    invoke-direct {v0, v1, v2}, Llm1;-><init>(II)V

    sput-object v0, Llm1;->s:Llm1;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, Llm1;->i:I

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Landroidx/glance/session/SessionWorker;)V
    .locals 0

    const/16 p1, 0xb

    iput p1, p0, Llm1;->i:I

    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Llm1;->i:I

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Luh0;->c()LaB0;

    move-result-object v0

    return-object v0

    :pswitch_0
    sget v0, LVq0;->b:I

    new-instance v0, LCZ;

    invoke-direct {v0}, LCZ;-><init>()V

    return-object v0

    :pswitch_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    new-instance v0, Lrh2;

    invoke-direct {v0}, Lrh2;-><init>()V

    return-object v0

    :pswitch_3
    sget-object v0, Luh2;->a:LF92;

    return-object v0

    :pswitch_4
    const/4 v0, 0x0

    int-to-float v0, v0

    new-instance v1, LGV;

    invoke-direct {v1, v0}, LGV;-><init>(F)V

    return-object v1

    :pswitch_5
    new-instance v0, LfT1;

    invoke-direct {v0}, LfT1;-><init>()V

    return-object v0

    :pswitch_6
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_7
    new-instance v0, LeJ1;

    invoke-direct {v0}, LeJ1;-><init>()V

    return-object v0

    :pswitch_8
    return-object v1

    :pswitch_9
    new-instance v0, Lja;

    new-instance v1, Landroid/graphics/PathMeasure;

    invoke-direct {v1}, Landroid/graphics/PathMeasure;-><init>()V

    invoke-direct {v0, v1}, Lja;-><init>(Landroid/graphics/PathMeasure;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
