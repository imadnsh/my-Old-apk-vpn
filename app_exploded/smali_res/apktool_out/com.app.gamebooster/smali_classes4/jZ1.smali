.class public final LjZ1;
.super LmZ1;
.source "SourceFile"


# static fields
.field public static final d:LTk1;


# instance fields
.field public final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LTk1;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LTk1;-><init>(I)V

    sput-object v0, LjZ1;->d:LTk1;

    return-void
.end method

.method public constructor <init>(IIZ)V
    .locals 2

    const-string v0, "topDismiss"

    const-string v1, "onDismiss"

    invoke-direct {p0, p1, v0, p2, v1}, LmZ1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    iput-boolean p3, p0, LjZ1;->c:Z

    return-void
.end method


# virtual methods
.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "isNativeDismiss"

    iget-boolean v2, p0, LjZ1;->c:Z

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    return-object v0
.end method
