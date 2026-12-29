.class public abstract LPY;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LRH;

.field public static final b:LHT;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LRH;

    const v1, 0x3ecccccd    # 0.4f

    const/4 v2, 0x0

    const v3, 0x3e4ccccd    # 0.2f

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v2, v3, v4}, LRH;-><init>(FFFF)V

    sput-object v0, LPY;->a:LRH;

    new-instance v0, LRH;

    invoke-direct {v0, v2, v2, v3, v4}, LRH;-><init>(FFFF)V

    new-instance v0, LRH;

    invoke-direct {v0, v1, v2, v4, v4}, LRH;-><init>(FFFF)V

    new-instance v0, LHT;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LHT;-><init>(I)V

    sput-object v0, LPY;->b:LHT;

    return-void
.end method
