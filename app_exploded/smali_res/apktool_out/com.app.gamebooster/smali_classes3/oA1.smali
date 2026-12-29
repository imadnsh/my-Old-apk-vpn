.class public final LoA1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final t:Ljava/lang/String;


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public b:Ljava/lang/String;

.field public c:Lcom/facebook/react/bridge/JSBundleLoader;

.field public d:Ljava/lang/String;

.field public e:Landroid/app/Application;

.field public f:Z

.field public g:LKS;

.field public h:Z

.field public i:Lcom/facebook/react/common/LifecycleState;

.field public j:Lcom/facebook/react/bridge/JSExceptionHandler;

.field public k:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

.field public final l:I

.field public final m:I

.field public n:Lcom/facebook/react/bridge/UIManagerProvider;

.field public o:LqB1;

.field public p:LTA1;

.field public q:LqS;

.field public r:Lyw;

.field public s:LTm1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    const-class v0, LoA1;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, LoA1;->t:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LoA1;->a:Ljava/util/ArrayList;

    const/4 v0, 0x1

    iput v0, p0, LoA1;->l:I

    const/4 v0, -0x1

    iput v0, p0, LoA1;->m:I

    return-void
.end method
