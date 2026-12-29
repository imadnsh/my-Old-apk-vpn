.class public final Ll52;
.super Ld20;
.source "SourceFile"

# interfaces
.implements Lt41;


# static fields
.field public static final d:Lxh1;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lxh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ll52;->d:Lxh1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIIZ)V
    .locals 0

    invoke-direct {p0, p2, p3}, Ld20;-><init>(II)V

    iput-object p1, p0, Ll52;->a:Ljava/lang/String;

    iput p4, p0, Ll52;->b:I

    iput-boolean p5, p0, Ll52;->c:Z

    return-void
.end method


# virtual methods
.method public final getCoalescingKey()S
    .locals 2

    iget v0, p0, Ll52;->b:I

    mul-int/lit8 v0, v0, 0xa

    iget-boolean v1, p0, Ll52;->c:Z

    add-int/2addr v0, v1

    int-to-short v0, v0

    return v0
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "tabKey"

    iget-object v2, p0, Ll52;->a:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "repeatedSelectionHandledBySpecialEffect"

    iget-boolean v2, p0, Ll52;->c:Z

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "topNativeFocusChange"

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    const-string v0, "onNativeFocusChange"

    return-object v0
.end method
