.class public final LoD$f;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LoD;->getFcmParams()Lt50;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:LoD;


# direct methods
.method public constructor <init>(LoD;)V
    .locals 0

    iput-object p1, p0, LoD$f;->i:LoD;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    new-instance v0, Lt50;

    iget-object v1, p0, LoD$f;->i:LoD;

    const-string v2, "fcmParams"

    invoke-direct {v0, v1, v2}, Lt50;-><init>(LQ01;Ljava/lang/String;)V

    return-object v0
.end method
