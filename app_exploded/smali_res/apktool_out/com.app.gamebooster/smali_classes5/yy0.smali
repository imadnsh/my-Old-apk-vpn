.class public final Lyy0;
.super Ld20;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lcom/facebook/react/bridge/WritableMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    iput-object p3, p0, Lyy0;->a:Ljava/lang/String;

    iput-object p4, p0, Lyy0;->b:Lcom/facebook/react/bridge/WritableMap;

    return-void
.end method


# virtual methods
.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, Lyy0;->b:Lcom/facebook/react/bridge/WritableMap;

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lyy0;->a:Ljava/lang/String;

    return-object v0
.end method
