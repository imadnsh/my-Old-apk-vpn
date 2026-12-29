.class public abstract LoZ;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Llf2;

.field public static final b:Llf2;

.field public static final c:Llf2;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LRH;

    const v1, 0x3f19999a    # 0.6f

    const/high16 v2, 0x3f800000    # 1.0f

    const v3, 0x3ecccccd    # 0.4f

    const/4 v4, 0x0

    invoke-direct {v0, v3, v4, v1, v2}, LRH;-><init>(FFFF)V

    new-instance v1, Llf2;

    sget-object v2, LPY;->a:LRH;

    const/16 v3, 0x78

    const/4 v4, 0x2

    invoke-direct {v1, v3, v2, v4}, Llf2;-><init>(ILNY;I)V

    sput-object v1, LoZ;->a:Llf2;

    new-instance v1, Llf2;

    const/16 v2, 0x96

    invoke-direct {v1, v2, v0, v4}, Llf2;-><init>(ILNY;I)V

    sput-object v1, LoZ;->b:Llf2;

    new-instance v1, Llf2;

    invoke-direct {v1, v3, v0, v4}, Llf2;-><init>(ILNY;I)V

    sput-object v1, LoZ;->c:Llf2;

    return-void
.end method
