.class public final LIG0;
.super Ld20;
.source "SourceFile"


# static fields
.field public static final f:LHG0;

.field public static final g:LHG0;

.field public static final h:LHG0;

.field public static final i:LHG0;


# instance fields
.field public final a:LHG0;

.field public final b:D

.field public final c:D

.field public final d:I

.field public final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LHG0;->b:LHG0;

    sput-object v0, LIG0;->f:LHG0;

    sget-object v0, LHG0;->c:LHG0;

    sput-object v0, LIG0;->g:LHG0;

    sget-object v0, LHG0;->d:LHG0;

    sput-object v0, LIG0;->h:LHG0;

    sget-object v0, LHG0;->e:LHG0;

    sput-object v0, LIG0;->i:LHG0;

    return-void
.end method

.method public constructor <init>(IILHG0;DDII)V
    .locals 1

    const-string v0, "event"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    iput-object p3, p0, LIG0;->a:LHG0;

    iput-wide p4, p0, LIG0;->b:D

    iput-wide p6, p0, LIG0;->c:D

    iput p8, p0, LIG0;->d:I

    iput p9, p0, LIG0;->e:I

    return-void
.end method


# virtual methods
.method public final canCoalesce()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "progress"

    iget-wide v2, p0, LIG0;->c:D

    invoke-interface {v0, v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v1, "height"

    iget-wide v2, p0, LIG0;->b:D

    invoke-interface {v0, v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v1, "duration"

    iget v2, p0, LIG0;->d:I

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v1, "target"

    iget v2, p0, LIG0;->e:I

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LIG0;->a:LHG0;

    iget-object v0, v0, LHG0;->a:Ljava/lang/String;

    return-object v0
.end method
