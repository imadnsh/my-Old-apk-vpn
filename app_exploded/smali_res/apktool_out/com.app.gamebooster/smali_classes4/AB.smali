.class public abstract LAB;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LwB;

.field public static final b:LwB;

.field public static final c:LwB;

.field public static final d:LwB;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LAb;->B:LAb;

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, 0x4a2e9f5b    # 2861014.8f

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LAB;->a:LwB;

    sget-object v0, LAb;->C:LAb;

    new-instance v1, LwB;

    const v3, 0x27dd6364

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LAB;->b:LwB;

    sget-object v0, LAb;->D:LAb;

    new-instance v1, LwB;

    const v3, 0x4980ad16    # 1054114.8f

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LAB;->c:LwB;

    sget-object v0, LAb;->E:LAb;

    new-instance v1, LwB;

    const v3, 0x1893f97f

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LAB;->d:LwB;

    return-void
.end method
